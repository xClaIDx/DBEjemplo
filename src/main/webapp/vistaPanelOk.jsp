<%-- 
    Document   : vistaPanelOk
    Created on : May 14, 2026, 11:46:08 AM
    Author     : rpedrolm
--%>

<%@ page contentType="text/html" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <title>Gestión de Usuarios</title>
    
    <meta charset="UTF-8">
    <script src="https://cdn.tailwindcss.com"></script>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
</head>
<body class="bg-slate-50 p-10">

    <div class="max-w-5xl mx-auto bg-white shadow-xl rounded-xl overflow-hidden border border-slate-200">
        <div class="bg-slate-800 px-6 py-4 flex justify-between items-center">
            <h2 class="text-white font-semibold text-lg">Usuarios del Sistema</h2>
            <button class="bg-emerald-500 hover:bg-emerald-600 text-white text-xs font-bold py-2 px-4 rounded shadow transition duration-200 uppercase">
                <i class="fas fa-plus mr-1"></i> Nuevo
            </button>
        </div>

        <table class="w-full text-left border-collapse">
            <thead>
                <tr class="bg-slate-100 border-b border-slate-200 text-slate-600 text-xs uppercase tracking-wider">
                    <th class="px-6 py-4 font-bold">ID</th>
                    <th class="px-6 py-4 font-bold">Nombre</th>
                    <th class="px-6 py-4 font-bold">Rol</th>
                    <th class="px-6 py-4 font-bold text-center">Acciones</th>
                </tr>
            </thead>
            <tbody class="divide-y divide-slate-100">
                
                
                <c:forEach items="${listaUsuarios}" var="fila">
                    <tr class="hover:bg-blue-50/50 transition-colors duration-150">
                        <td class="px-6 py-4 text-sm text-slate-500 font-mono">
                            #${fila[0]}
                        </td>
                        <td class="px-6 py-4 text-sm font-semibold text-slate-700">
                            ${fila[1]}
                        </td>
                        <td class="px-6 py-4">
                            <span class="text-[10px] font-bold px-2.5 py-1 rounded bg-slate-100 text-slate-600 border border-slate-200 uppercase">
                                ${fila[2]}
                            </span>
                        </td>
                        <td class="px-6 py-4">
                            <div class="flex justify-center gap-2">
                                <button class="w-8 h-8 flex items-center justify-center rounded-full text-blue-600 hover:bg-blue-100 transition-all" title="Editar">
                                    <i class="fas fa-pen text-xs"></i>
                                </button>
                                <button class="w-8 h-8 flex items-center justify-center rounded-full text-red-500 hover:bg-red-100 transition-all" title="Eliminar">
                                    <i class="fas fa-trash-alt text-xs"></i>
                                </button>
                            </div>
                        </td>
                    </tr>
                </c:forEach>
                

                <%-- Mensaje si la lista está vacía --%>
                <c:if test="${empty listaUsuarios}">
                    <tr>
                        <td colspan="4" class="px-6 py-10 text-center text-slate-400 italic">
                            No hay datos disponibles para mostrar.
                        </td>
                    </tr>
                </c:if>

            </tbody>
        </table>
    </div>

</body>
</html>