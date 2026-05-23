import { useState, useEffect } from "react";

function MyRequests({ usuario, apiUrlSolicitudes, onBack }) {
  const [solicitudes, setSolicitudes] = useState([]);
  const [cargando, setCargando] = useState(true);
  const [error, setError] = useState("");

  useEffect(() => {
    const rut = usuario?.rut;
    if (!rut) return;

    const controller = new AbortController();

    fetch(`${apiUrlSolicitudes}/paciente/${rut}`, { signal: controller.signal })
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
  }, [usuario, apiUrlSolicitudes]);

  return (
    <div className="page">
      <div className="dashboard-shell">
        <button className="link-button" onClick={onBack}>
          Volver
        </button>

        <h1>Mis solicitudes</h1>
        <p className="subtitle">
          Paciente: {usuario?.nombre || "Paciente RedNorte"}
        </p>

        {cargando && <p className="subtitle">Cargando solicitudes...</p>}

        {error && <div className="message error">{error}</div>}

        {!cargando && solicitudes.length === 0 && !error && (
          <p className="subtitle">No tienes solicitudes registradas.</p>
        )}

        {solicitudes.length > 0 && (
          <section className="table-card">
            <table>
              <thead>
                <tr>
                  <th>Especialidad</th>
                  <th>Motivo</th>
                  <th>Centro</th>
                  <th>Prioridad</th>
                  <th>Estado</th>
                  <th>Fecha</th>
                </tr>
              </thead>
              <tbody>
                {solicitudes.map((sol) => (
                  <tr key={sol.id}>
                    <td>{sol.especialidad}</td>
                    <td>{sol.motivo}</td>
                    <td>{sol.centroMedico}</td>
                    <td>{sol.prioridad}</td>
                    <td>{sol.estado}</td>
                    <td>
                      {sol.fechaSolicitud
                        ? new Date(sol.fechaSolicitud).toLocaleDateString("es-CL")
                        : "-"}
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

export default MyRequests;
