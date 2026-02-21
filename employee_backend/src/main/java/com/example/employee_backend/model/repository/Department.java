import org.springframework.beans.factory.annotation.Autowired;

@Autowired
private com.example.ems.repository.DepartmentRepository departmentRepository;

public Department getDepartmentByName(String name) {
    return departmentRepository.findByName(name);
}