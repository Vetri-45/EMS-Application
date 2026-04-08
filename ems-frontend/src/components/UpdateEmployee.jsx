import { useEffect, useState } from "react";
import EmployeeService from "../Services/EmployeeService.js";
import { useNavigate, useParams } from "react-router-dom";

function UpdateEmployee() {
  const { id } = useParams();
  const navigate = useNavigate();

  const [employee, setEmployee] = useState({
    firstName: "",
    lastName: "",
    email: ""
  });

  // ✅ Load existing employee
  useEffect(() => {
    EmployeeService.getEmployeeById(id)
      .then((res) => {
        setEmployee(res.data);
      })
      .catch((err) => {
        console.error("Error fetching employee:", err);
      });
  }, [id]);

  // ✅ Handle input change
  const handleChange = (e) => {
    setEmployee({ ...employee, [e.target.name]: e.target.value });
  };

  // ✅ Update employee
  const updateEmployee = (e) => {
    e.preventDefault();

    EmployeeService.updateEmployee(id, employee)
      .then(() => {
        navigate("/"); // go back to list
      })
      .catch((err) => {
        console.error("Update error:", err);
        alert("Update failed");
      });
  };

  return (
    <div className="container mt-5 d-flex justify-content-center">
      <div className="col-md-6">

      <div className="card-custom">
        <h2 className="form-title text-center mb-4">
          ✏️ Update Employee
        </h2>

     <form onSubmit={updateEmployee}>

  <div className="form-group">
    <label className="form-label">First Name</label>
    <input
      type="text"
      name="firstName"
      placeholder="Enter First Name"
      className="form-control"
      onChange={handleChange}
      required
    />
  </div>

  <div className="form-group">
    <label className="form-label">Last Name</label>
    <input
      type="text"
      name="lastName"
      placeholder="Enter Last Name"
      className="form-control"
      onChange={handleChange}
      required
    />
  </div>

  <div className="form-group">
    <label className="form-label">Email</label>
    <input
      type="email"
      name="email"
      placeholder="Enter Email"
      className="form-control"
      onChange={handleChange}
      required
    />
  </div>

  <div className="d-flex justify-content-between mt-4">
    <button type="button" className="btn btn-back" onClick={() => navigate("/")}>
      ⬅ Back
    </button>

    <button type="submit" className="btn btn-update">
      💾 Save
    </button>
  </div>

</form>
    </div>
    </div>
    </div>
  );
}

export default UpdateEmployee;