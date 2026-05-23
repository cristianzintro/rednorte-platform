import { useEffect, useMemo, useState } from "react";

function formatearFecha(fecha) {
  if (!fecha) {
    return "Sin hora publicada";
  }

  return new Intl.DateTimeFormat("es-CL", {
    dateStyle: "short",
    timeStyle: "short",
  }).format(new Date(fecha));
}

function Specialties({ apiUrlDoctores, onCreateRequest, onBack }) {
  const [especialidades, setEspecialidades] = useState([]);
  const [busqueda, setBusqueda] = useState("");
  const [cargando, setCargando] = useState(true);
  const [error, setError] = useState("");

  useEffect(() => {
    const controller = new AbortController();

    async function cargarEspecialidades() {
      setCargando(true);
      setError("");

      try {
        const response = await fetch(`${apiUrlDoctores}/resumen-especialidades`, {
          signal: controller.signal,
        });

        if (!response.ok) {
          throw new Error("No se pudieron cargar las especialidades médicas");
        }

        const data = await response.json();
        setEspecialidades(data);
      } catch (err) {
        if (err.name !== "AbortError") {
          setError(err.message);
        }
      } finally {
        setCargando(false);
      }
    }

    cargarEspecialidades();

    return () => controller.abort();
  }, [apiUrlDoctores]);

  const especialidadesFiltradas = useMemo(() => {
    const texto = busqueda.trim().toLowerCase();

    if (!texto) {
      return especialidades;
    }

    return especialidades.filter((item) =>
      item.especialidad.toLowerCase().includes(texto)
    );
  }, [busqueda, especialidades]);

  const totalMedicos = especialidades.reduce(
    (total, item) => total + Number(item.medicosDisponibles || 0),
    0
  );

  const totalPacientes = especialidades.reduce(
    (total, item) => total + Number(item.pacientesEnEspera || 0),
    0
  );

  return (
    <div className="page">
      <div className="dashboard-shell">
        <button className="link-button" onClick={onBack}>
          Volver
        </button>

        <header className="dashboard-header">
          <div>
            <p className="eyebrow">RedNorte Salud</p>
            <h1>Especialidades médicas</h1>
            <p className="subtitle">
              Consulta disponibilidad real por especialidad, médicos activos,
              centros asociados y pacientes actualmente en espera.
            </p>
          </div>
        </header>

        <section className="summary-grid">
          <article className="summary-card">
            <span>Especialidades activas</span>
            <strong>{especialidades.length}</strong>
          </article>

          <article className="summary-card">
            <span>Médicos disponibles</span>
            <strong>{totalMedicos}</strong>
          </article>

          <article className="summary-card">
            <span>Pacientes en espera</span>
            <strong>{totalPacientes}</strong>
          </article>
        </section>

        <div className="toolbar">
          <input
            value={busqueda}
            onChange={(e) => setBusqueda(e.target.value)}
            placeholder="Buscar especialidad..."
          />
        </div>

        {cargando && <p className="subtitle">Cargando especialidades...</p>}

        {error && <div className="message error">{error}</div>}

        {!cargando && !error && especialidadesFiltradas.length === 0 && (
          <p className="subtitle">No hay especialidades disponibles.</p>
        )}

        <section className="dashboard-grid">
          {especialidadesFiltradas.map((item) => (
            <article className="option-card specialty-card" key={item.especialidad}>
              <div className="card-topline">
                <h3>{item.especialidad}</h3>
                <span className="availability-pill">{item.nivelDemanda}</span>
              </div>

              <div className="specialty-stats">
                <div>
                  <span>Médicos</span>
                  <strong>{item.medicosDisponibles}</strong>
                </div>

                <div>
                  <span>En espera</span>
                  <strong>{item.pacientesEnEspera}</strong>
                </div>
              </div>

              <p>
                <strong>Próxima hora:</strong>{" "}
                {formatearFecha(item.proximaHoraDisponible)}
              </p>

              <p>
                <strong>Centros:</strong>{" "}
                {item.centrosMedicos?.length
                  ? item.centrosMedicos.join(", ")
                  : "Sin centros asociados"}
              </p>

              <button
                className="btn full"
                type="button"
                onClick={() => onCreateRequest(item.especialidad)}
              >
                Solicitar atención
              </button>
            </article>
          ))}
        </section>
      </div>
    </div>
  );
}

export default Specialties;