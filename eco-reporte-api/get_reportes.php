<?php
header("Content-Type: application/json; charset=UTF-8");
include 'db.php';

$sql = "SELECT r.id, r.latitud, r.longitud, r.descripcion, r.estado, r.fecha_reporte, u.nombre 
        FROM reportes r 
        INNER JOIN usuarios u ON r.id_usuario = u.id
        ORDER BY r.fecha_reporte DESC";

$result = $conn->query($sql);

$reportes = [];

if ($result->num_rows > 0) {
    while ($row = $result->fetch_assoc()) {
        $reportes[] = $row;
    }
}

echo json_encode([
    "success" => true,
    "data" => $reportes
]);

$conn->close();
?>