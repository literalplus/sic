package li.l1t.sic.model;

import org.hibernate.annotations.SQLRestriction;
import org.hibernate.validator.constraints.Length;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.Valid;

/**
 * Represents a sic quote, associated with a person.
 *
 * @author <a href="http://xxyy.github.io/">xxyy</a>
 * @since 2016-02-14
 */
@Entity
@Table(name = "sic_quote")
@SQLRestriction("deleted=false")
public class Quote extends IdentifiableEntity {
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "person_id", updatable = false, nullable = false)
    private Person person;

    @Column(nullable = false, columnDefinition = "TEXT")
    @Valid
    @Length(max = 256)
    private String text;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "creator_name", updatable = false)
    private RegisteredUser creator;

    @Column(nullable = false, columnDefinition = "VARCHAR(255)", name = "sub_text")
    @Valid
    @Length(max = 140)
    private String subText; //any additional text added after the name, like occasion or date

    @Column(nullable = false, name = "vote_count")
    private int voteCount;

    @Column(nullable = false)
    private boolean deleted;

    protected Quote() { }

    public Quote(Person person) {
        this(0, person);
    }

    public Quote(int id, Person person) {
        super(id);
        this.person = person;
    }

    public Person getPerson() {
        return person;
    }

    public String getText() {
        // Legacy newline support
        return text.replace("\\n", "\n");
    }

    public void setText(String text) {
        this.text = text;
    }

    public RegisteredUser getCreator() {
        return creator;
    }

    public void setCreator(RegisteredUser creator) {
        this.creator = creator;
    }

    public String getSubText() {
        return subText;
    }

    public void setSubText(String subText) {
        this.subText = subText;
    }

    public int getVoteCount() {
        return voteCount;
    }

    public void setVoteCount(int voteCount) {
        this.voteCount = voteCount;
    }

    public void setPerson(Person person) {
        this.person = person;
    }

    public boolean isDeleted() {
        return deleted;
    }

    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }

    public boolean hasSubText() {
        return getSubText() != null && !getSubText().isEmpty();
    }

    @Override
    public String toString() {
        return "Quote{" +
                "person=" + person +
                ", text='" + text + '\'' +
                ", creator=" + creator +
                ", subText='" + subText + '\'' +
                ", voteCount=" + voteCount +
                ", deleted=" + deleted +
                '}';
    }
}
