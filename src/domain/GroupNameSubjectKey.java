package domain;

import java.util.Objects;

public class GroupNameSubjectKey {
    private String groupName;
    private Subject subject;

    public GroupNameSubjectKey(String groupName, Subject subject) {
        this.groupName = groupName;
        this.subject = subject;
    }

    public String getGroupName() {
        return groupName;
    }

    public Subject getSubject() {
        return subject;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        GroupNameSubjectKey that = (GroupNameSubjectKey) o;
        return Objects.equals(groupName, that.groupName) && subject == that.subject;
    }

    @Override
    public int hashCode() {
        return Objects.hash(groupName, subject);
    }
}
