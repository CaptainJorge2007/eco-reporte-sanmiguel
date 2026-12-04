<?php
header("Content-Type: application/json; charset=UTF-8");
include 'db.php';

$id_usuario = $_POST['id_usuario'] ?? '';
$latitud = $_POST['latitud'] ?? '';
$longitud = $_POST['longitud'] ?? '';
$descripcion = $_POST['descripcion'] ?? '';

if (empty($id_usuario) || empty($latitud) || empty($longitud) || empty($descripcion)) {
    echo json_encode([
        "success" => false,
        "message" => "Todos los campos son requeridos"
    ]);
    exit;
}

$sql = "INSERT INTO reportes (id_usuario, latitud, longitud, descripcion, estado) 
        VALUES (?, ?, ?, ?, 'pendiente')";

$stmt = $conn->prepare($sql);
$stmt->bind_param("idss", $id_usuario, $latitud, $longitud, $descripcion);

if ($stmt->execute()) {
    echo json_encode([
        "success" => true,
        "message" => "Reporte creado exitosamente",
        "id_reporte" => $stmt->insert_id
    ]);
} else {
    echo json_encode([
        "success" => false,
        "message" => "Error al crear el reporte: " . $conn->error
    ]);
}

$stmt->close();
$conn->close();
?>