package kh.edu.rupp.retailstore.service.serviceInterface;

import kh.edu.rupp.retailstore.dto.user.ResetPassword;

import java.util.List;

public interface UserService<C,U,R> {
    public R create(C createRequest);
    public List<R> getAll();
    public R updateByNumberPhone(String id,U updateRequest);
    public void deleteByNumberPhone(String numberPhone);
    public R getByNumberPhone(String id);
    public List<R> pagination(Integer pageNo, Integer pageSize);
    public List<R> searchProductBySlug(String slug);
    void resetPassword(ResetPassword resetPassword);
}
