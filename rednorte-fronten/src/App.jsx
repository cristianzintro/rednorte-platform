import { useState } from "react";
import "./App.css";

import Home from "./pages/Home";
import Login from "./pages/Login";
import Register from "./pages/Register";
import PatientDashboard from "./pages/PatientDashboard";
import WorkerDashboard from "./pages/WorkerDashboard";
import Doctors from "./pages/Doctors";
import Specialties from "./pages/Specialties";
import CreateRequest from "./pages/CreateRequest";
import MyRequests from "./pages/MyRequests";
import WorkerRequests from "./pages/WorkerRequests";

const API_BASE_URL = "http://localhost:8080/api";

const API_URL = `${API_BASE_URL}/auth`;
const API_URL_SOLICITUDES = `${API_BASE_URL}/solicitudes`;
const API_URL_DOCTORES = `${API_BASE_URL}/doctores`;

function App() {
  const [currentPage, setCurrentPage] = useState("home");
  const [userType, setUserType] = useState(null);
  const [usuario, setUsuario] = useState(null);
  const [especialidadSeleccionada, setEspecialidadSeleccionada] = useState("");

  const navigate = (page) => {
    setCurrentPage(page);
  };

  const seleccionarTipoUsuario = (tipo) => {
    setUserType(tipo);
    setCurrentPage("login");
  };

  const cerrarSesion = () => {
    setUsuario(null);
    setUserType(null);
    setEspecialidadSeleccionada("");
    setCurrentPage("home");
  };

  const iniciarSesionCorrecta = (usuarioAutenticado) => {
    setUsuario(usuarioAutenticado);

    if (usuarioAutenticado.rol === "ADMINISTRADOR" || userType === "trabajador") {
      setCurrentPage("worker-dashboard");
    } else {
      setCurrentPage("patient-dashboard");
    }
  };

  const irACrearSolicitudConEspecialidad = (especialidad) => {
    setEspecialidadSeleccionada(especialidad);
    setCurrentPage("create-request");
  };

  if (currentPage === "home") {
    return <Home onSelectUserType={seleccionarTipoUsuario} />;
  }

  if (currentPage === "login") {
    return (
      <Login
        apiUrl={API_URL}
        userType={userType}
        onLoginSuccess={iniciarSesionCorrecta}
        onGoRegister={() => setCurrentPage("register")}
        onBack={() => setCurrentPage("home")}
      />
    );
  }

  if (currentPage === "register") {
    return (
      <Register
        apiUrl={API_URL}
        onRegisterSuccess={() => setCurrentPage("login")}
        onBack={() => setCurrentPage("login")}
      />
    );
  }

  if (currentPage === "patient-dashboard") {
    return (
      <PatientDashboard
        usuario={usuario}
        onNavigate={navigate}
        onLogout={cerrarSesion}
      />
    );
  }

  if (currentPage === "worker-dashboard") {
    return (
      <WorkerDashboard
        usuario={usuario}
        apiUrlSolicitudes={API_URL_SOLICITUDES}
        onNavigate={navigate}
        onLogout={cerrarSesion}
      />
    );
  }

  if (currentPage === "doctors") {
    return (
      <Doctors
        apiUrlDoctores={API_URL_DOCTORES}
        onBack={() => setCurrentPage("patient-dashboard")}
      />
    );
  }

  if (currentPage === "specialties") {
    return (
      <Specialties
        apiUrlDoctores={API_URL_DOCTORES}
        onCreateRequest={irACrearSolicitudConEspecialidad}
        onBack={() => setCurrentPage("patient-dashboard")}
      />
    );
  }

  if (currentPage === "create-request") {
    return (
      <CreateRequest
        usuario={usuario}
        apiUrlSolicitudes={API_URL_SOLICITUDES}
        apiUrlDoctores={API_URL_DOCTORES}
        especialidadInicial={especialidadSeleccionada}
        onBack={() => setCurrentPage("patient-dashboard")}
      />
    );
  }

  if (currentPage === "my-requests") {
    return (
      <MyRequests
        usuario={usuario}
        apiUrlSolicitudes={API_URL_SOLICITUDES}
        onBack={() => setCurrentPage("patient-dashboard")}
      />
    );
  }

  if (currentPage === "worker-requests") {
    return (
      <WorkerRequests
        usuario={usuario}
        apiUrlSolicitudes={API_URL_SOLICITUDES}
        onBack={() => setCurrentPage("worker-dashboard")}
      />
    );
  }

  return <Home onSelectUserType={seleccionarTipoUsuario} />;
}

export default App;