async function findRoute() {

    const source =
        document.getElementById("source").value;

    const destination =
        document.getElementById("destination").value;

    if (source === destination) {

        document.getElementById("distance").innerText = 0;

        document.getElementById("path").innerText =
            source;

        return;
    }

    try {

        const response =
            await fetch(
                `http://localhost:8080/route?source=${source}&destination=${destination}`
            );

        const data =
            await response.json();

        document.getElementById("distance").innerText =
            data.distance;

        document.getElementById("path").innerText =
            data.path;

    } catch (error) {

        console.error(error);

        document.getElementById("distance").innerText =
            "Server Error";

        document.getElementById("path").innerText =
            "Unable to fetch route";
    }
}