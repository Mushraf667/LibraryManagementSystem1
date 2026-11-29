class FacultyMember extends LibraryMember {
    FacultyMember(int id, String name) {
        super(id, name, "Faculty");
    }
    @Override
    int calculateBorrowLimit() {
        return 5;
    }
}