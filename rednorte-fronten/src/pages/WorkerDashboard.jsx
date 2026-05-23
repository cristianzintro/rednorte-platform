import { useState, useEffect } from "react";

function WorkerDashboard({ usuario, apiUrlSolicitudes, onNavigate, onLogout }) {
  const [solicitudes, setSolicitudes] = useState([]);
  const [cargando, setCargando] = useState(true);

  useEffect(() => {
    const controller = new AbortController();

    fetch(apiUrlSolicitudes, { signal: controller.signal })
      .then((res) => {
        if (!res.ok) throw new Error("Error al cargar solicitudes");
        return res.json();
      })
      .then((data) => {
        setSolicitudes(data.slice(0, 5));
      })
      .catch(() => {})
      .finally(() => {
        setCargando(false);
      });

    return () => controller.abort();
  }, [apiUrlSolicitudes]);

  return (
    <div className="page">
      <div className="dashboard-shell">
        <header className="dashboard-header">
          <div>
            <p className="eyebrow">Panel Trabajador</p>
            <h1>Bienvenido/a, {usuario?.nombre || "trabajador"}</h1>
            <p className="subtitle">
              Gestión interna de solicitudes, listas de espera y reasignaciones.
            </p>
          </div>

          <button className="btn secondary" onClick={onLogout}>
            Cerrar sesión
          </button>
        </header>

        <section className="table-card">
          <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center", marginBottom: "16px" }}>
            <h2 style={{ margin: 0 }}>Solicitudes recientes</h2>
            <button className="btn" onClick={() => onNavigate("worker-requests")}>
              Gestionar lista de espera
            </button>
          </div>

          {cargando ? (
            <p className="subtitle">Cargando solicitudes...</p>
          ) : solicitudes.length === 0 ? (
            <p className="subtitle">No hay solicitudes registradas.</p>
          ) : (
            <table>
              <thead>
                <tr>
                  <th>Paciente</th>
                  <th>RUT</th>
                  <th>Especialidad</th>
                  <th>Prioridad</th>
                  <th>Estado</th>
                  <th>Centro</th>
                </tr>
              </thead>
              <tbody>
                {solicitudes.map((sol) => (
                  <tr key={sol.id}>
                    <td>{sol.nombrePaciente}</td>
                    <td>{sol.rutPaciente}</td>
                    <td>{sol.especialidad}</td>
                    <td>{sol.prioridad}</td>
                    <td>{sol.estado}</td>
                    <td>{sol.centroMedico}</td>
                  </tr>
                ))}
              </tbody>
            </table>
          )}
        </section>
      </div>
    </div>
  );
}

export default WorkerDashboard;
