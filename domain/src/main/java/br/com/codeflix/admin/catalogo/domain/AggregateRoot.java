package br.com.codeflix.admin.catalogo.domain;

@SuppressWarnings("java:S119")
public abstract class AggregateRoot<ID extends Identifier> extends Entity<ID> {

    protected AggregateRoot(final ID id) {
        super(id);
    }
}
