package ch.lenglet;

import jakarta.persistence.EntityManager;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.ScrollMode;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @Autowired
    private EntityManager entityManager;

    @Transactional
    @GetMapping(path = "/consume")
    void consume() {
        try (final var scrollableResults = this.entityManager.createQuery("""
                        select e
                        from Event e
                        where e.status = 'TO_CONSUME'
                        order by e.id asc
                        """)
                .unwrap(Query.class)
                .setFetchSize(1)
                .setLockOptions(new LockOptions(LockMode.PESSIMISTIC_WRITE)
                        .setLockMode(LockMode.UPGRADE_SKIPLOCKED)
                        .setFollowOnLocking(false))
                .scroll(ScrollMode.FORWARD_ONLY)) {
            if (scrollableResults.next()) {
                final var entity = scrollableResults.get();
            }
        }
    }
}
