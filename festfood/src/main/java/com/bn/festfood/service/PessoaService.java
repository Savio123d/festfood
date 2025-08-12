package com.bn.festfood.service;

import com.bn.festfood.model.PessoaModel;
import com.bn.festfood.repository.PessoaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PessoaService {

    @Autowired
    private PessoaRepository pessoaRepository;

    public PessoaModel save(PessoaModel pessoaModel) {
        return pessoaRepository.save(pessoaModel);
    }

    public List<PessoaModel> findAll() {
        return pessoaRepository.findAll();
    }
}

    public Optional<PessoaModel> findById(Long id) {
        return pessoaRepository.findById(id);
    }

    public void delete(PessoaModel pessoaModel) {
        pessoaRepository.delete(pessoaModel);
    }
}