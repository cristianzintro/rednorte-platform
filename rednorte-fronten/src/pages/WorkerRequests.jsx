import { useState, useEffect } from "react";

const ESTADOS = ["PENDIENTE", "EN_ESPERA", "ASIGNADA", "REASIGNADA", "CANCELADA", "ATENDIDA"];

function WorkerRequests({ apiUrlSolicitudes, onBack }) {
  const [solicitudes, setSolicitudes] = useState([]);
  const [cargando, setCargando] = useState(true);
  const [error, setError] = useState("");
  const [filtroEstado, setFiltroEstado] = useState("");
  const [refetchKey, setRefetchKey] = useState(0);

  useEffect(() => {
    const controller = new AbortController();

    fetch(apiUrlSolicitudes, { signal: controller.signal })
      .then((res) => {
        if (!res.ok) throw new Error("Error al cargar solicitudes");
        return res.json();
      })
      .then((data) => {
        setSolicitudes(data);
      })
      .catch((err) => {
        if (err.name !== "AbortError") setError(err.message);
      })
      .finally(() => {
        setCargando(false);
      });

    return () => controller.abort();
  }, [apiUrlSolicitudes, refetchKey]);

  const actualizarEstado = async (id, nuevoEstado) => {
    try {
      const res = await fetch(`${apiUrlSolicitudes}/${id}/estado?estado=${nuevoEstado}`, {
        method: "PUT",
      });
      if (!res.ok) throw new Error("Error al actualizar estado");
      setSolicitudes((prev) =>
        prev.map((sol) => (sol.id === id ? { ...sol, estado: nuevoEstado } : sol))
      );
    } catch (err) {
      setError(err.message);
    }
  };

  const solicitudesFiltradas = filtroEstado
    ? solicitudes.filter((sol) => sol.estado === filtroEstado)
    : solicitudes;

  return (
    <div className="page">
      <div className="dashboard-shell">
        <header className="dashboard-header">
          <div>
            <button className="link-button" onClick={onBack}>
              Volver al panel
            </button>
            <h1>Lista de Espera</h1>
            <p className="subtitle">
              Gestiona todas las solicitudes médicas y sus estados.
            </p>
          </div>

          <button className="btn secondary" onClick={() => setRefetchKey((k) => k + 1)}>
            Actualizar
          </button>
        </header>

        <div style={{ marginBottom: "16px" }}>
          <label htmlFor="filtro">Filtrar por estado: </label>
          <select
            id="filtro"
            value={filtroEstado}
            onChange={(e) => setFiltroEstado(e.target.value)}
            style={{ width: "auto", display: "inline-block" }}
          >
            <option value="">Todos</option>
            {ESTADOS.map((est) => (
              <option key={est} value={est}>
                {est}
              </option>
            ))}
          </select>
        </div>

        {error && <div className="message error">{error}</div>}

        {cargando ? (
          <p className="subtitle">Cargando solicitudes...</p>
        ) : solicitudesFiltradas.length === 0 ? (
          <p className="subtitle">No hay solicitudes{ filtroEstado ? ` con estado "${filtroEstado}"` : "" }.</p>
        ) : (
          <section className="table-card">
            <table>
              <thead>
                <tr>
                  <th>ID</th>
                  <th>Paciente</th>
                  <th>RUT</th>
                  <th>Especialidad</th>
                  <th>Prioridad</th>
                  <th>Estado</th>
                  <th>Centro</th>
                  <th>Acción</th>
                </tr>
              </thead>
              <tbody>
                {solicitudesFiltradas.map((sol) => (
                  <tr key={sol.id}>
                    <td>{sol.id}</td>
                    <td>{sol.nombrePaciente}</td>
                    <td>{sol.rutPaciente}</td>
                    <td>{sol.especialidad}</td>
                    <td>{sol.prioridad}</td>
                    <td>{sol.estado}</td>
                    <td>{sol.centroMedico}</td>
                    <td>
                      <select
                        value=""
                        onChange={(e) => {
                          if (e.target.value) actualizarEstado(sol.id, e.target.value);
                        }}
                        style={{ width: "auto", fontSize: "0.85rem", padding: "6px 8px" }}
                      >
                        <option value="" disabled>
                          Cambiar a...
                        </option>
                        {ESTADOS.filter((est) => est !== sol.estado).map((est) => (
                          <option key={est} value={est}>
                            {est}
                          </option>
                        ))}
                      </select>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </section>
        )}
      </div>
    </div>
  );
}

export default WorkerRequests;
