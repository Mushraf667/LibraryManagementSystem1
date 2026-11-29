class StudentMember extends LibraryMember {
    StudentMember(int id, String name) {
        super(id, name, "Student");
    }
    @Override
    int calculateBorrowLimit() {
        return 3;
    }
}