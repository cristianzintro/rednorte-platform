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

function Doctors({ apiUrlDoctores, onBack }) {
  const [doctores, setDoctores] = useState([]);
  const [busqueda, setBusqueda] = useState("");
  const [especialidadFiltro, setEspecialidadFiltro] = useState("Todas");
  const [cargando, setCargando] = useState(true);
  const [error, setError] = useState("");

  useEffect(() => {
    const controller = new AbortController();

    async function cargarDoctores() {
      setCargando(true);
      setError("");

      try {
        const response = await fetch(apiUrlDoctores, {
          signal: controller.signal,
        });

        if (!response.ok) {
          throw new Error("No se pudieron cargar los doctores");
        }

        const data = await response.json();
        setDoctores(data);
      } catch (err) {
        if (err.name !== "AbortError") {
          setError(err.message);
        }
      } finally {
        setCargando(false);
      }
    }

    cargarDoctores();

    return () => controller.abort();
  }, [apiUrlDoctores]);

  const especialidades = useMemo(() => {
    return [
      "Todas",
      ...new Set(doctores.map((doctor) => doctor.especialidad).filter(Boolean)),
    ];
  }, [doctores]);

  const doctoresFiltrados = useMemo(() => {
    const texto = busqueda.trim().toLowerCase();

    return doctores.filter((doctor) => {
      const coincideEspecialidad =
        especialidadFiltro === "Todas" ||
        doctor.especialidad === especialidadFiltro;

      const nombreCompleto = `${doctor.nombre} ${doctor.apellido}`.toLowerCase();

      const coincideBusqueda =
        !texto ||
        nombreCompleto.includes(texto) ||
        doctor.especialidad?.toLowerCase().includes(texto) ||
        doctor.centroMedico?.toLowerCase().includes(texto) ||
        doctor.registroMedico?.toLowerCase().includes(texto);

      return coincideEspecialidad && coincideBusqueda;
    });
  }, [busqueda, doctores, especialidadFiltro]);

  return (
    <div className="page">
      <div className="dashboard-shell">
        <button className="link-button" onClick={onBack}>
          Volver
        </button>

        <header className="dashboard-header">
          <div>
            <p className="eyebrow">RedNorte Salud</p>
            <h1>Doctores disponibles</h1>
            <p className="subtitle">
              Profesionales activos de la red, separados por especialidad,
              centro médico y próxima disponibilidad.
            </p>
          </div>
        </header>

        <div className="toolbar two-columns">
          <input
            value={busqueda}
            onChange={(e) => setBusqueda(e.target.value)}
            placeholder="Buscar doctor, centro o registro..."
          />

          <select
            value={especialidadFiltro}
            onChange={(e) => setEspecialidadFiltro(e.target.value)}
          >
            {especialidades.map((especialidad) => (
              <option key={especialidad}>{especialidad}</option>
            ))}
          </select>
        </div>

        {cargando && <p className="subtitle">Cargando doctores...</p>}

        {error && <div className="message error">{error}</div>}

        {!cargando && !error && doctoresFiltrados.length === 0 && (
          <p className="subtitle">No hay doctores disponibles para el filtro seleccionado.</p>
        )}

        <section className="dashboard-grid">
          {doctoresFiltrados.map((doctor) => (
            <article className="option-card doctor-card" key={doctor.id}>
              <div className="card-topline">
                <h3>
                  Dr/a. {doctor.nombre} {doctor.apellido}
                </h3>
                <span className="availability-pill">{doctor.disponibilidad}</span>
              </div>

              <p>
                <strong>Especialidad:</strong> {doctor.especialidad}
              </p>

              <p>
                <strong>Centro médico:</strong> {doctor.centroMedico}
              </p>

              <p>
                <strong>Registro médico:</strong> {doctor.registroMedico}
              </p>

              <p>
                <strong>Próxima hora:</strong>{" "}
                {formatearFecha(doctor.proximaHoraDisponible)}
              </p>
            </article>
          ))}
        </section>
      </div>
    </div>
  );
}

export default Doctors;