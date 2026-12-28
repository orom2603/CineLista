function ListaEstrenos() {

    const [estrenos, setEstrenos] = React.useState([]);

    React.useEffect(() => {
        fetch("/api/estrenos")
            .then(res => res.json())
            .then(data => {
                setEstrenos(data);
            })
            .catch(error => {
                console.error("Error al obtener los estrenos:", error);
            });
    }, []);

    return (
        <>
            {estrenos.map(estreno => (
                <TarjetaEstreno
                    key={estreno.id}
                    titulo={estreno.titulo}
                    fechaEstreno={estreno.fechaEstreno}
                    genero={estreno.genero}
                    plataforma={estreno.plataforma}
                />
            ))}
        </>
    );
}

const contenedor = document.getElementById("lista-estrenos");
const raiz = ReactDOM.createRoot(contenedor);
raiz.render(<ListaEstrenos />);
