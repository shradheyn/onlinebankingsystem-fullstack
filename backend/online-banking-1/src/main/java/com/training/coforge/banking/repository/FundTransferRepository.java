package com.training.coforge.banking.repository;

import com.training.coforge.banking.model.FundTransfer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FundTransferRepository extends JpaRepository<FundTransfer, Long> {
    List<FundTransfer> findAllByFromAccount_User_UserIdOrToAccount_User_UserId(Long fromUserId, Long toUserId);
}
