package com.zona_fit.service;

import com.zona_fit.model.Cliente;

import java.util.List;

public interface IClienteService {
     List<Cliente> listarClientes();
     Cliente buscarClientePorId (Integer idCliente);
     void guardarCliente(Cliente cliente);
     void eliminarCliente(Cliente cliente);

     }
