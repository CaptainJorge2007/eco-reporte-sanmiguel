<?php
header("Content-Type: application/json; charset=UTF-8");
include 'db.php';

$correo = $_POST['correo'] ?? '';
$password = $_POST['password'] ?? '';

if (empty($correo) || empty($password)) {
    echo json_encode(["success" => false, "message" => "Correo y contraseña son requeridos"]);
    exit;
}

$sql = "SELECT id, nombre, rol FROM usuarios WHERE correo = ? AND password = ?";
$stmt = $conn->prepare($sql);
$stmt->bind_param("ss", $correo, $password);
$stmt->execute();
$result = $stmt->get_result();

if ($result->num_rows > 0) {
    $usuario = $result->fetch_assoc();
    echo json_encode([
        "success" => true,
        "message" => "Login exitoso",
        "data" => $usuario
    ]);
} else {
    echo json_encode([
        "success" => false,
        "message" => "Correo o contraseña incorrectos"
    ]);
}

$stmt->close();
$conn->close();
?>