import { useState, useCallback } from "react";

const TIPOS = ["Inauguración", "Taller", "Conferencia"];
const ESCENARIOS = ["Aula magna", "Sala de cómputo", "Zona de cultivos"];

const initialForm = {
  horaInicio: "",
  horaFin: "",
  nombre: "",
  descripcion: "",
  tipo: "",
  escenario: "",
  cupo: "",
  confNombre: "",
  confPerfil: "",
  confDesc: "",
};

export default function NuevaConferencia() {
  const [form, setForm] = useState(initialForm);
  const [photoURL, setPhotoURL] = useState(null);
  const [logoURL, setLogoURL] = useState(null);
  const [cvName, setCvName] = useState(null);
  const [darkMode, setDarkMode] = useState(false);

  const handleChange = (e) => {
    const { name, value } = e.target;
    setForm((prev) => ({ ...prev, [name]: value }));
  };

  const handlePhoto = useCallback((e) => {
    const file = e.target.files[0];
    if (file) setPhotoURL(URL.createObjectURL(file));
  }, []);

  const handleLogo = useCallback((e) => {
    const file = e.target.files[0];
    if (file) setLogoURL(URL.createObjectURL(file));
  }, []);

  const handleCV = useCallback((e) => {
    const file = e.target.files[0];
    if (file) setCvName(file.name);
  }, []);

  const handleCancelar = () => {
    setForm(initialForm);
    setPhotoURL(null);
    setLogoURL(null);
    setCvName(null);
  };

  const handleCrear = () => {
    if (!form.nombre) {
      alert("El nombre de la conferencia es requerido.");
      return;
    }
    // Aquí conectarás con tu API de Spring Boot
    // Ejemplo:
    // const formData = new FormData();
    // Object.entries(form).forEach(([k, v]) => formData.append(k, v));
    // await fetch("http://localhost:8080/api/conferencias", { method: "POST", body: formData });
    alert(`Conferencia "${form.nombre}" lista para enviar al backend.`);
  };

  const isEmpty =
    !form.nombre &&
    !form.descripcion &&
    !form.tipo &&
    !form.confNombre &&
    !form.confPerfil &&
    !photoURL &&
    !logoURL;

  const theme = {
    bg: darkMode ? "#1a1a1a" : "#f0fdf4",
    topbar: darkMode ? "#111" : "#2d2d2d",
    panelBg: darkMode ? "rgba(74,222,128,0.08)" : "rgba(134,239,172,0.18)",
    text: darkMode ? "#f1f5f9" : "#1e293b",
    muted: darkMode ? "#94a3b8" : "#64748b",
    inputBg: darkMode ? "#1e293b" : "#ffffff",
    inputBorder: darkMode ? "#334155" : "#cbd5e1",
    inputText: darkMode ? "#f1f5f9" : "#1e293b",
  };

  return (
    <div style={{ display: "flex", flexDirection: "column", minHeight: "100vh", background: theme.bg, fontFamily: "system-ui, sans-serif" }}>
      {/* Topbar */}
      <div style={{ background: theme.topbar, color: "#fff", padding: "10px 18px", fontSize: 14, fontWeight: 500, display: "flex", justifyContent: "space-between", alignItems: "center" }}>
        NuevaConferencia
        <div style={{ display: "flex", alignItems: "center", gap: 8, fontSize: 13 }}>
          Modo oscuro
          <button
            onClick={() => setDarkMode((d) => !d)}
            style={{
              width: 36, height: 20, borderRadius: 10,
              background: darkMode ? "#4ade80" : "#555",
              border: "none", cursor: "pointer", position: "relative", transition: "background 0.2s",
            }}
          >
            <span style={{
              position: "absolute", top: 3,
              left: darkMode ? 19 : 3,
              width: 14, height: 14, borderRadius: "50%",
              background: "#fff", transition: "left 0.2s",
            }} />
          </button>
        </div>
      </div>

      {/* Main grid */}
      <div style={{ display: "grid", gridTemplateColumns: "1fr 1fr", gap: 20, padding: 20, flex: 1 }}>

        {/* Panel Previsualización */}
        <div style={{ background: theme.panelBg, borderRadius: 12, padding: 24 }}>
          <h2 style={{ textAlign: "center", fontSize: 16, fontWeight: 500, color: theme.text, marginBottom: 20, letterSpacing: "0.05em" }}>
            PREVISUALIZACIÓN
          </h2>

          {isEmpty ? (
            <p style={{ color: theme.muted, fontSize: 13, fontStyle: "italic" }}>
              Completa el formulario para ver la previsualización...
            </p>
          ) : (
            <div style={{ fontSize: 13, color: theme.text }}>
              {form.tipo && <p style={{ fontWeight: 500, fontSize: 14 }}>{form.tipo}</p>}
              {form.nombre && <p style={{ fontWeight: 500, fontSize: 15, marginTop: 4 }}>{form.nombre}</p>}
              {form.descripcion && <p style={{ color: theme.muted, fontStyle: "italic", marginTop: 2 }}>Descripción: {form.descripcion}</p>}
              {(form.horaInicio || form.horaFin) && (
                <p style={{ color: theme.muted, fontStyle: "italic", marginTop: 2 }}>
                  Horario: {form.horaInicio || "?"} – {form.horaFin || "?"}
                </p>
              )}
              {form.escenario && <p style={{ color: theme.muted, fontStyle: "italic", marginTop: 2 }}>Lugar: {form.escenario}</p>}
              {form.cupo && <p style={{ color: theme.muted, fontStyle: "italic", marginTop: 2 }}>Cupo: {form.cupo} personas</p>}

              {photoURL && (
                <img
                  src={photoURL}
                  alt="Fotografía del conferencista"
                  style={{ width: 70, height: 70, borderRadius: "50%", objectFit: "cover", marginTop: 10, border: "1px solid #cbd5e1" }}
                />
              )}

              {form.confNombre && <p style={{ fontWeight: 500, marginTop: 10 }}>{form.confNombre}</p>}
              {form.confPerfil && <p style={{ color: theme.muted, fontStyle: "italic", marginTop: 2 }}>Perfil: {form.confPerfil}</p>}
              {form.confDesc && <p style={{ color: theme.muted, fontStyle: "italic", marginTop: 2 }}>Descripción: {form.confDesc}</p>}
              {cvName && <p style={{ color: theme.muted, fontStyle: "italic", marginTop: 4 }}>CV: {cvName}</p>}

              {logoURL && (
                <img
                  src={"../../public/img/fondo_claro.jpg"}
                  alt="Logo institución"
                  style={{ maxWidth: 90, marginTop: 10, borderRadius: 4 }}
                />
              )}
            </div>
          )}
        </div>

        {/* Panel Formulario */}
        <div style={{ background: theme.panelBg, borderRadius: 12, padding: 24, overflowY: "auto" }}>
          <h2 style={{ textAlign: "center", fontSize: 16, fontWeight: 500, color: theme.text, marginBottom: 16, letterSpacing: "0.05em" }}>
            NUEVA CONFERENCIA
          </h2>

          <SectionLabel label="Datos de la Conferencia" theme={theme} first />

          {/* Hora */}
          <FormRow label="Hora:" theme={theme}>
            <div style={{ display: "flex", gap: 6, flex: 1 }}>
              <input style={inputStyle(theme)} type="time" name="horaInicio" value={form.horaInicio} onChange={handleChange} />
              <input style={inputStyle(theme)} type="time" name="horaFin" value={form.horaFin} onChange={handleChange} />
            </div>
          </FormRow>

          <FormRow label="Nombre:" theme={theme}>
            <input style={inputStyle(theme)} type="text" name="nombre" value={form.nombre} onChange={handleChange} placeholder="Ingrese el nombre de la conferencia" />
          </FormRow>

          <FormRow label="Descripción:" theme={theme} alignTop>
            <textarea style={{ ...inputStyle(theme), height: 60, resize: "none" }} name="descripcion" value={form.descripcion} onChange={handleChange} placeholder="Ingrese una descripción de la conferencia, materiales a ocupar, en caso de requerirse." />
          </FormRow>

          <FormRow label="Tipo:" theme={theme}>
            <select style={inputStyle(theme)} name="tipo" value={form.tipo} onChange={handleChange}>
              <option value="">Seleccionar</option>
              {TIPOS.map((t) => <option key={t}>{t}</option>)}
            </select>
          </FormRow>

          <FormRow label="Escenario:" theme={theme}>
            <select style={inputStyle(theme)} name="escenario" value={form.escenario} onChange={handleChange}>
              <option value="">Seleccionar</option>
              {ESCENARIOS.map((e) => <option key={e}>{e}</option>)}
            </select>
          </FormRow>

          <FormRow label="Cupo:" theme={theme}>
            <input style={inputStyle(theme)} type="number" name="cupo" value={form.cupo} onChange={handleChange} placeholder="Ingrese el cupo de la conferencia" min="1" />
          </FormRow>

          <SectionLabel label="Datos del Conferencista" theme={theme} />

          <FormRow label="Nombre:" theme={theme}>
            <input style={inputStyle(theme)} type="text" name="confNombre" value={form.confNombre} onChange={handleChange} placeholder="Ingrese el nombre del conferencista" />
          </FormRow>

          <FormRow label="Perfil:" theme={theme}>
            <input style={inputStyle(theme)} type="text" name="confPerfil" value={form.confPerfil} onChange={handleChange} placeholder="Ingrese el perfil profesional" />
          </FormRow>

          <FormRow label="Descripción:" theme={theme} alignTop>
            <textarea style={{ ...inputStyle(theme), height: 60, resize: "none" }} name="confDesc" value={form.confDesc} onChange={handleChange} placeholder="Ingrese una descripción del conferencista" />
          </FormRow>

          {/* Archivos */}
          <div style={{ display: "flex", gap: 20, justifyContent: "center", marginTop: 12 }}>
            <FileUpload label="Fotografía" accept="image/*" onChange={handlePhoto} />
            <FileUpload label="Logo" accept="image/*" onChange={handleLogo} />
            <FileUpload label="CV" accept=".pdf,.doc,.docx" onChange={handleCV} />
          </div>

          {/* Botones */}
          <div style={{ display: "flex", gap: 12, justifyContent: "center", marginTop: 20 }}>
            <button onClick={handleCrear} style={btnStyle("#3b82f6")}>Crear</button>
            <button onClick={handleCancelar} style={btnStyle("#3b82f6")}>Cancelar</button>
          </div>
        </div>
      </div>

      <footer style={{ textAlign: "center", fontSize: 12, color: theme.muted, padding: "10px", borderTop: "0.5px solid #e2e8f0" }}>
        Todos los derechos reservados 2026.
      </footer>
    </div>
  );
}

// Componentes auxiliares
function SectionLabel({ label, theme, first }) {
  return (
    <p style={{
      fontSize: 12, fontWeight: 500, color: theme.muted,
      textAlign: "center",
      margin: first ? "0 0 10px" : "14px 0 8px",
      borderTop: first ? "none" : `0.5px solid ${theme.inputBorder}`,
      paddingTop: first ? 0 : 12,
    }}>
      {label}
    </p>
  );
}

function FormRow({ label, children, theme, alignTop }) {
  return (
    <div style={{ display: "flex", gap: 10, marginBottom: 10, alignItems: alignTop ? "flex-start" : "center" }}>
      <span style={{ fontSize: 13, color: theme.text, minWidth: 82, paddingTop: alignTop ? 6 : 0 }}>{label}</span>
      {children}
    </div>
  );
}

function FileUpload({ label, accept, onChange }) {
  return (
    <div style={{ display: "flex", flexDirection: "column", alignItems: "center", gap: 4 }}>
      <span style={{ fontSize: 11, color: "#64748b" }}>{label}:</span>
      <label style={{
        width: 38, height: 38, borderRadius: 8, background: "#3b82f6",
        display: "flex", alignItems: "center", justifyContent: "center",
        cursor: "pointer", position: "relative", overflow: "hidden",
      }}>
        <UploadIcon />
        <input type="file" accept={accept} onChange={onChange} style={{ position: "absolute", inset: 0, opacity: 0, cursor: "pointer" }} />
      </label>
    </div>
  );
}

function UploadIcon() {
  return (
    <svg width="18" height="18" fill="none" stroke="#fff" strokeWidth="2" viewBox="0 0 24 24">
      <path d="M21 15v4a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2v-4" />
      <polyline points="17 8 12 3 7 8" />
      <line x1="12" y1="3" x2="12" y2="15" />
    </svg>
  );
}

function inputStyle(theme) {
  return {
    flex: 1, padding: "6px 10px",
    border: `0.5px solid ${theme.inputBorder}`,
    borderRadius: 6, fontSize: 13,
    background: theme.inputBg,
    color: theme.inputText,
    width: "100%",
    outline: "none",
    fontFamily: "inherit",
  };
}

function btnStyle(bg) {
  return {
    padding: "8px 32px", borderRadius: 8,
    fontSize: 13, fontWeight: 500,
    cursor: "pointer", border: "none",
    background: bg, color: "#fff",
  };
}