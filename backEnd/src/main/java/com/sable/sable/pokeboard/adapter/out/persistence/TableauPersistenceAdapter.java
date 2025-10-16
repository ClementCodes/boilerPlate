package com.sable.sable.pokeboard.adapter.out.persistence;

import com.sable.sable.pokeboard.adapter.out.persistence.mapper.TableauMapper;
import com.sable.sable.pokeboard.adapter.out.persistence.repository.TableauJpaRepository;
import com.sable.sable.pokeboard.domain.model.Tableau;
import com.sable.sable.pokeboard.domain.port.out.TableauRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Component
@RequiredArgsConstructor
@Transactional
public class TableauPersistenceAdapter implements TableauRepositoryPort {

    private final TableauJpaRepository tableauJpaRepository;
    private final TableauMapper tableauMapper;

    @Override
    public Optional<Tableau> findById(Long id) {
        return tableauJpaRepository.findById(id)
                .map(tableauMapper::toDomain);
    }

    @Override
    public Tableau save(Tableau tableau) {
        // TODO: La logique de mapping pour le propriétaire devra être complétée
        // lors de l'implémentation des cas d'usage de création/mise à jour.
        var tableauEntity = tableauMapper.toEntity(tableau);
        var savedEntity = tableauJpaRepository.save(tableauEntity);
        return tableauMapper.toDomain(savedEntity);
    }
}
