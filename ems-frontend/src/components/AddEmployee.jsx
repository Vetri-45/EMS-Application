import { useState } from "react";
import EmployeeService from "../Services/EmployeeService.js";
import { useNavigate } from "react-router-dom";

function AddEmployee() {
  const [employee, setEmployee] = useState({
    firstName: "",
    lastName: "",
    email: ""
  });

  const navigate = useNavigate();

  const handleChange = (e) => {
    setEmployee({ ...employee, [e.target.name]: e.target.value });
  };

  const saveEmployee = (e) => {
    e.preventDefault();
    EmployeeService.createEmployee(employee).then(() => {
      navigate("/");
    });
  };

return (
    <div className="container mt-5">
    <div className="card-custom">
      <h2 className="mb-4">Add Employee</h2>

      <form onSubmit={saveEmployee}>
        <input
          type="text"
          name="firstName"
          placeholder="First Name"
          className="form-control mb-3"
          onChange={handleChange}
        />

        <input
          type="text"
          name="lastName"
          placeholder="Last Name"
          className="form-control mb-3"
          onChange={handleChange}
        />

        <input
          type="email"
          name="email"
          placeholder="Email"
          className="form-control mb-3"
          onChange={handleChange}
        />

        <button className="btn btn-gradient w-100">Save</button>
      </form>
    </div>
  </div>
);
}

export default AddEmployee;
