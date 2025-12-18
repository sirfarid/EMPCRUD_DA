package controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.actions.DispatchAction;

import bean.Employee;
import dao.EmployeeDao;

public class EmpCrudController extends DispatchAction {

	//DispatchAction class is not suitable for I18N, LookupDispatchAction class and EventDispatchAction class
	
	// We should not override execute and dispatch methods
	// We have to write custom methods. Signature of methods and return type should
	// be equal to execute method
	// Name of methods should equal to button values

	public ActionForward save(ActionMapping am, ActionForm af, HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		Employee emp = (Employee) af;
		EmployeeDao dao = new EmployeeDao();
		int i = dao.save(emp.getId(), emp.getName(), emp.getEmail(), emp.getAddress());
		if(i!=0) {
		return am.findForward("success");
		} else {
			return am.findForward("fail");
		}
	}

	public ActionForward update(ActionMapping am, ActionForm af, HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		Employee emp = (Employee) af;
		EmployeeDao dao = new EmployeeDao();
		boolean b = dao.update(emp.getId(), emp.getName(), emp.getEmail(), emp.getAddress());
		if (b) {
			return am.findForward("success");
		} else {
			return am.findForward("fail");
		}
	}

	public ActionForward delete(ActionMapping am, ActionForm af, HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		Employee emp = (Employee) af;
		EmployeeDao dao = new EmployeeDao();
		boolean b = dao.delete(emp.getId());
		if (b) {
			return am.findForward("success");
		} else {
			return am.findForward("fail");
		}
	}

	public ActionForward find(ActionMapping am, ActionForm af, HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		Employee emp = (Employee) af;
		EmployeeDao dao = new EmployeeDao();
		List list = dao.find(emp.getId());
		req.setAttribute("list", list);
		return am.findForward("find");
	}

	public ActionForward findAll(ActionMapping am, ActionForm af, HttpServletRequest req, HttpServletResponse res)
			throws Exception {
		Employee emp = (Employee) af;
		EmployeeDao dao = new EmployeeDao();
		List list = dao.findAll();
		req.setAttribute("list", list);
		return am.findForward("findall");
	}
}
