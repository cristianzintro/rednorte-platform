import { useEffect, useState } from "react";

function CreateRequest({
  usuario,
  apiUrlSolicitudes,
  apiUrlDoctores,
  especialidadInicial,
  onBack,
}) {
  const [especialidades, setEspecialidades] = useState([
    "Medicina General",
    "Cardiología",
    "Traumatología",
    "Pediatría",
    "Neurología",
  ]);

  const [formData, setFormData] = useState({
    especialidad: especialidadInicial || "Medicina General",
    motivo: "",
    prioridad: "Media",
    centroMedico: "Hospital RedNorte Central",
  });

  const [mensaje, setMensaje] = useState("");
  const [error, setError] = useState("");
  const [enviando, setEnviando] = useState(false);

  useEffect(() => {
    if (especialidadInicial) {
      setFormData((prev) => ({
        ...prev,
        especialidad: especialidadInicial,
      }));
    }
  }, [especialidadInicial]);

  useEffect(() => {
    const controller = new AbortController();

    async function cargarEspecialidades() {
      if (!apiUrlDoctores) {
        return;
      }

      try {
        const response = await fetch(`${apiUrlDoctores}/resumen-especialidades`, {
          signal: controller.signal,
        });

        if (!response.ok) {
          return;
        }

        const data = await response.json();
        const nombresEspecialidades = data
          .map((item) => item.especialidad)
          .filter(Boolean);

        if (nombresEspecialidades.length > 0) {
          setEspecialidades(nombresEspecialidades);

          setFormData((prev) => ({
            ...prev,
            especialidad:
              especialidadInicial ||
              nombresEspecialidades.includes(prev.especialidad)
                ? prev.especialidad
                : nombresEspecialidades[0],
          }));
        }
      } catch (err) {
        if (err.name !== "AbortError") {
          console.warn("No se pudieron cargar especialidades dinámicas");
        }
      }
    }

    cargarEspecialidades();

    return () => controller.abort();
  }, [apiUrlDoctores, especialidadInicial]);

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value,
    });
  };

  const enviarSolicitud = async (e) => {
    e.preventDefault();
    setEnviando(true);
    setMensaje("");
    setError("");

    try {
      const response = await fetch(apiUrlSolicitudes, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
          rutPaciente: usuario?.rut || "",
          nombrePaciente: `${usuario?.nombre || "Paciente"} ${usuario?.apellido || "RedNorte"}`.trim(),
          especialidad: formData.especialidad,
          motivo: formData.motivo,
          prioridad: formData.prioridad,
          estado: "EN_ESPERA",
          centroMedico: formData.centroMedico,
        }),
      });

      if (!response.ok) {
        throw new Error("Error al crear la solicitud");
      }

      setMensaje("Solicitud creada exitosamente. Pronto recibirás noticias.");
      setFormData({ ...formData, motivo: "" });
    } catch (err) {
      setError(err.message);
    } finally {
      setEnviando(false);
    }
  };

  return (
    <div className="page">
      <div className="card">
        <button className="link-button" onClick={onBack}>
          Volver
        </button>

        <h1>Solicitar hora médica</h1>
        <p className="subtitle">
          Paciente: {usuario?.nombre || "Paciente RedNorte"}
        </p>

        {mensaje && <div className="message success">{mensaje}</div>}
        {error && <div className="message error">{error}</div>}

        <form className="form" onSubmit={enviarSolicitud}>
          <label>Especialidad</label>
          <select
            name="especialidad"
            value={formData.especialidad}
            onChange={handleChange}
          >
            {especialidades.map((especialidad) => (
              <option key={especialidad}>{especialidad}</option>
            ))}
          </select>

          <label>Motivo de consulta</label>
          <textarea
            name="motivo"
            value={formData.motivo}
            onChange={handleChange}
            placeholder="Describe brevemente el motivo de atención"
            required
          />

          <label>Prioridad</label>
          <select
            name="prioridad"
            value={formData.prioridad}
            onChange={handleChange}
          >
            <option>Baja</option>
            <option>Media</option>
            <option>Alta</option>
          </select>

          <label>Centro preferido</label>
          <select
            name="centroMedico"
            value={formData.centroMedico}
            onChange={handleChange}
          >
            <option>Hospital RedNorte Central</option>
            <option>CESFAM RedNorte Norte</option>
            <option>CESFAM RedNorte Sur</option>
            <option>Clínica RedNorte Norte</option>
            <option>Centro de Especialidades RedNorte</option>
          </select>

          <button className="btn" type="submit" disabled={enviando}>
            {enviando ? "Enviando..." : "Enviar solicitud"}
          </button>
        </form>
      </div>
    </div>
  );
}

export default CreateRequest;