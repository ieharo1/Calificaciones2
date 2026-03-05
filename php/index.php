<?php
header('Content-Type: application/json');
$host = getenv('DB_HOST') ?: 'db';
$db = getenv('DB_NAME') ?: 'grades';
$user = getenv('DB_USER') ?: 'grades_user';
$pass = getenv('DB_PASSWORD') ?: 'grades_pass';

try {
    $dsn = "mysql:host=$host;dbname=$db;charset=utf8mb4";
    $pdo = new PDO($dsn, $user, $pass);
    echo json_encode(["status" => "ok", "service" => "calificaciones2", "db" => "connected"]);
} catch (Exception $e) {
    echo json_encode(["status" => "degraded", "service" => "calificaciones2", "db" => "not-connected"]);
}
