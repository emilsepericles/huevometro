<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <title>Huevómetro</title>
  <link rel="preconnect" href="https://fonts.googleapis.com">
  <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
  <link href="https://fonts.googleapis.com/css2?family=Chau+Philomene+One&family=Lora:ital,wght@1,500&display=swap" rel="stylesheet">
  <link rel="stylesheet" href="css/style.css">
</head>
<body>

  <h1>HUEV<img src="images/pollito.png" alt="🐣" class="img-pollito">METRO</h1>

  <div class="instrucciones">
    <p class="paso">Paso 1: pone el huevo en una olla con agua</p>
    <p class="paso">Paso 2: Cuando el agua hierva, apretá el huevómetro!</p>
  </div>

  <div class="circulos">

    <div class="contenedor-huevo">
      <div class="circulo" id="circ-suave" onclick="interactuar('suave')">
        <p class="nombre">suave</p>
        <p class="tiempo" id="tiempo-suave">5:00</p>
      </div>
      <button class="btn-reset" onclick="resetear('suave')">resetear</button>
    </div>

    <div class="contenedor-huevo">
      <div class="circulo" id="circ-medio" onclick="interactuar('medio')">
        <p class="nombre">medio</p>
        <p class="tiempo" id="tiempo-medio">8:00</p>
      </div>
      <button class="btn-reset" onclick="resetear('medio')">resetear</button>
    </div>

    <div class="contenedor-huevo">
      <div class="circulo" id="circ-duro" onclick="interactuar('duro')">
        <p class="nombre">duro</p>
        <p class="tiempo" id="tiempo-duro">11:00</p>
      </div>
      <button class="btn-reset" onclick="resetear('duro')">resetear</button>
    </div>

  </div>

  <script>
    function actualizarPantalla(data) {
        document.getElementById('tiempo-suave').textContent = data.suave.tiempo;
        document.getElementById('tiempo-medio').textContent = data.medio.tiempo;
        document.getElementById('tiempo-duro').textContent  = data.duro.tiempo;
    }

    setInterval(function() {
        fetch('huevometroServlet')
          .then(response => response.json())
          .then(data => actualizarPantalla(data))
          .catch(err => console.error("Error leyendo el estado:", err));
    }, 1000);

    function interactuar(huevo) {
        let tiempoActual = document.getElementById('tiempo-' + huevo).textContent;
        if (tiempoActual === "Listo!") {
            resetear(huevo);
        } else {
            fetch('huevometroServlet?accion=iniciar&huevo=' + huevo)
              .then(response => response.json())
              .then(data => actualizarPantalla(data))
              .catch(err => console.error("Error al iniciar/pausar:", err));
        }
    }

    function resetear(huevo) {
        fetch('huevometroServlet?accion=resetear&huevo=' + huevo)
          .then(response => response.json())
          .then(data => actualizarPantalla(data))
          .catch(err => console.error("Error al resetear:", err));
    }
  </script>

</body>
</html>