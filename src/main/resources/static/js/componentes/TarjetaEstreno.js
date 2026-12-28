function TarjetaEstreno({ titulo, fechaEstreno, genero, plataforma = "Por confirmar" }) {

    const [interesado, setInteresado] = React.useState(false);

    const alternarMarcado = () => {
        setInteresado(!interesado);
    };

    return (
        <li className="tarjeta-estreno">
            <h2>{titulo}</h2>
            <time dateTime={fechaEstreno}>{fechaEstreno.split("-").reverse().join("/")}</time>
            <p>Género: {genero}</p>
            <p>Plataforma: {plataforma}</p>
            <button type="button"
                className="btn-interes" aria-pressed={interesado}
                onClick={alternarMarcado}>
                {interesado ? "★ Me interesa" : "☆ Marcar interés"}
            </button>
        </li>
    );
}
