import { useEffect, useState } from "react";
import EmployeeService from "../Services/EmployeeService.js";
import { useNavigate } from "react-router-dom";
import "../App.css";

function EmployeeList() {
  const [employees, setEmployees] = useState([]);
  const navigate = useNavigate();

  useEffect(() => {
    fetchEmployees();
  }, []);

  const fetchEmployees = () => {
    EmployeeService.getAllEmployees()
      .then(res => setEmployees(res.data));
  };

  const deleteEmployee = (id) => {
    if (window.confirm("Delete this employee?")) {
      EmployeeService.deleteEmployee(id).then(() => fetchEmployees());
    }
  };

  return (
    <div className="container mt-5">
      
      <h1 className="text-center header mb-4">
        🚀 Employee Dashboard
      </h1>

      <div className="d-flex justify-content-end mb-3">
        <button
          className="btn btn-gradient"
          onClick={() => navigate("/add")}
        >
          + Add Employee
        </button>
      </div>

      <div className="card-custom">
        <table className="table table-custom text-center">
          <thead>
            <tr>
              <th>ID</th>
              <th>First</th>
              <th>Last</th>
              <th>Email</th>
              <th>Actions</th>
            </tr>
          </thead>

          <tbody>
            {employees.map(emp => (
              <tr key={emp.id}>
                <td>{emp.id}</td>
                <td>{emp.firstName}</td>
                <td>{emp.lastName}</td>
                <td>{emp.email}</td>
                <td>
                  <button
                    className="btn btn-warning btn-sm me-2"
                    onClick={() => navigate(`/update/${emp.id}`)}
                  >
                    ✏️
                  </button>

                  <button
                    className="btn btn-danger btn-sm"
                    onClick={() => deleteEmployee(emp.id)}
                  >
                    🗑️
                  </button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
}

export default EmployeeList;