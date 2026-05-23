INSERT INTO citas (paciente_id, especialidad, fecha_hora, estado)
VALUES (101, 'Cardiologia', '2026-05-20T10:00:00', 'AGENDADA');

INSERT INTO solicitudes_espera (paciente_id, especialidad, prioridad, fecha_solicitud, estado)
VALUES (202, 'Cardiologia', 5, '2026-05-10T09:00:00', 'EN_ESPERA');

INSERT INTO solicitudes_espera (paciente_id, especialidad, prioridad, fecha_solicitud, estado)
VALUES (203, 'Cardiologia', 3, '2026-05-09T09:00:00', 'EN_ESPERA');

INSERT INTO solicitudes_espera (paciente_id, especialidad, prioridad, fecha_solicitud, estado)
VALUES (204, 'Traumatologia', 4, '2026-05-08T09:00:00', 'EN_ESPERA');
