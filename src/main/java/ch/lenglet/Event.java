package ch.lenglet;

import jakarta.persistence.*;

@Entity
@Table(name = "event")
public class Event {

    @Id
    private long id;
    @Enumerated(value = EnumType.STRING)
    private Status status;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    private enum Status {
        CONSUMED,
        TO_CONSUME
    }
}
