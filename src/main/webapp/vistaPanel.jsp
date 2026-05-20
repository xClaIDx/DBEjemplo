<%-- 
    Document   : vistaPanel
    Created on : May 14, 2026, 11:36:29 AM
    Author     : rpedrolm
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>


<!DOCTYPE html>
<html lang="es">
<head>
    <title>Gestión de Usuarios</title>
    
    <meta charset="UTF-8">
    <script src="https://cdn.tailwindcss.com"></script>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
</head>
<body class="bg-gray-100 p-8">

    <div class="max-w-4xl mx-auto">
        <div class="flex justify-between items-center mb-6">
            <h2 class="text-2xl font-bold text-gray-800">Lista de Usuarios</h2>
            <button class="bg-blue-600 hover:bg-blue-700 text-white px-3 py-1.5 rounded-md text-sm flex items-center transition">
                <i class="fas fa-plus mr-2 text-xs"></i> Agregar
            </button>
        </div>

        <div class="bg-white shadow-md rounded-lg overflow-hidden">
            <table class="min-w-full leading-normal">
                <thead>
                    <tr class="bg-gray-50 border-b border-gray-200 text-gray-600 text-left text-xs uppercase font-semibold">
                        <th class="px-5 py-3">ID</th>
                        <th class="px-5 py-3">Nombre Completo</th>
                        <th class="px-5 py-3">Rol / Cargo</th>
                        <th class="px-5 py-3 text-center">Acciones</th>
                    </tr>
                </thead>
                <tbody class="text-sm text-gray-700">
                    <% 
                        String[][] lista = (String[][]) request.getAttribute("listaUsuarios");
                        if (lista != null) {
                            for (String[] fila : lista) {
                    %>
                    <tr class="border-b border-gray-100 hover:bg-gray-50 transition">
                        <td class="px-5 py-4"><%= fila[0] %></td>
                        <td class="px-5 py-4 font-medium"><%= fila[1] %></td>
                        <td class="px-5 py-4">
                            <span class="px-2 py-1 bg-green-100 text-green-700 rounded-full text-[10px] font-bold uppercase">
                                <%= fila[2] %>
                            </span>
                        </td>
                        <td class="px-5 py-4 text-center">
                            <div class="flex justify-center space-x-2">
                                <button title="Editar" class="p-1.5 text-blue-600 hover:bg-blue-50 rounded transition">
                                    <i class="fas fa-edit"></i>
                                </button>
                                <button title="Eliminar" class="p-1.5 text-red-600 hover:bg-red-50 rounded transition">
                                    <i class="fas fa-trash"></i>
                                </button>
                            </div>
                        </td>
                    </tr>
                    <% 
                            }
                        } 
                    %>
                </tbody>
            </table>
        </div>
    </div>

</body>
</html>

