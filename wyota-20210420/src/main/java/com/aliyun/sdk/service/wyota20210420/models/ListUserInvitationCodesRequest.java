// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.wyota20210420.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link ListUserInvitationCodesRequest} extends {@link RequestModel}
 *
 * <p>ListUserInvitationCodesRequest</p>
 */
public class ListUserInvitationCodesRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AdDomain")
    private String adDomain;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("EndUserId")
    private String endUserId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("InvitationCode")
    private String invitationCode;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SearchKeyword")
    private String searchKeyword;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("TerminalGroupId")
    private String terminalGroupId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("UserName")
    private String userName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("UserType")
    private String userType;

    private ListUserInvitationCodesRequest(Builder builder) {
        super(builder);
        this.adDomain = builder.adDomain;
        this.endUserId = builder.endUserId;
        this.invitationCode = builder.invitationCode;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.searchKeyword = builder.searchKeyword;
        this.status = builder.status;
        this.terminalGroupId = builder.terminalGroupId;
        this.userName = builder.userName;
        this.userType = builder.userType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListUserInvitationCodesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return adDomain
     */
    public String getAdDomain() {
        return this.adDomain;
    }

    /**
     * @return endUserId
     */
    public String getEndUserId() {
        return this.endUserId;
    }

    /**
     * @return invitationCode
     */
    public String getInvitationCode() {
        return this.invitationCode;
    }

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return searchKeyword
     */
    public String getSearchKeyword() {
        return this.searchKeyword;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return terminalGroupId
     */
    public String getTerminalGroupId() {
        return this.terminalGroupId;
    }

    /**
     * @return userName
     */
    public String getUserName() {
        return this.userName;
    }

    /**
     * @return userType
     */
    public String getUserType() {
        return this.userType;
    }

    public static final class Builder extends Request.Builder<ListUserInvitationCodesRequest, Builder> {
        private String adDomain; 
        private String endUserId; 
        private String invitationCode; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String searchKeyword; 
        private String status; 
        private String terminalGroupId; 
        private String userName; 
        private String userType; 

        private Builder() {
            super();
        } 

        private Builder(ListUserInvitationCodesRequest request) {
            super(request);
            this.adDomain = request.adDomain;
            this.endUserId = request.endUserId;
            this.invitationCode = request.invitationCode;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.searchKeyword = request.searchKeyword;
            this.status = request.status;
            this.terminalGroupId = request.terminalGroupId;
            this.userName = request.userName;
            this.userType = request.userType;
        } 

        /**
         * <p>Filters by enterprise AD domain name (applicable only to AD accounts). If this parameter is not specified, no filtering is performed.</p>
         * 
         * <strong>example:</strong>
         * <p>corp.example.com</p>
         */
        public Builder adDomain(String adDomain) {
            this.putBodyParameter("AdDomain", adDomain);
            this.adDomain = adDomain;
            return this;
        }

        /**
         * <p>The user logon name. Queries all matching records of the user by exact match of the logon name.</p>
         * 
         * <strong>example:</strong>
         * <p>user-001</p>
         */
        public Builder endUserId(String endUserId) {
            this.putBodyParameter("EndUserId", endUserId);
            this.endUserId = endUserId;
            return this;
        }

        /**
         * <p>The user-specific eight-digit management invitation code. Exact match is performed as a string, and leading zeros are retained.</p>
         * 
         * <strong>example:</strong>
         * <p>01234567</p>
         */
        public Builder invitationCode(String invitationCode) {
            this.putBodyParameter("InvitationCode", invitationCode);
            this.invitationCode = invitationCode;
            return this;
        }

        /**
         * <p>The page number. Pages start from 1. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.putBodyParameter("PageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries to return on each page. Valid values: 1 to 100. Default value: 20.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putBodyParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>Specifies the keyword for exact matching of the invitation code or the user logon name EndUserId. Leading and trailing whitespaces are removed.</p>
         * 
         * <strong>example:</strong>
         * <p>user-001</p>
         */
        public Builder searchKeyword(String searchKeyword) {
            this.putBodyParameter("SearchKeyword", searchKeyword);
            this.searchKeyword = searchKeyword;
            return this;
        }

        /**
         * <p>Filters by usage status. ACTIVE indicates that the binding is not completed, and USED indicates that the binding is completed. To determine whether the code has expired, read Expired.</p>
         * 
         * <strong>example:</strong>
         * <p>USED</p>
         */
        public Builder status(String status) {
            this.putBodyParameter("Status", status);
            this.status = status;
            return this;
        }

        /**
         * <p>Filters by the ID of the terminal group to which the invitation code belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>tg-example</p>
         */
        public Builder terminalGroupId(String terminalGroupId) {
            this.putBodyParameter("TerminalGroupId", terminalGroupId);
            this.terminalGroupId = terminalGroupId;
            return this;
        }

        /**
         * <p>The display name used to search for the user. If no matching user is found, an empty list is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>Xiaoyun</p>
         */
        public Builder userName(String userName) {
            this.putBodyParameter("UserName", userName);
            this.userName = userName;
            return this;
        }

        /**
         * <p>Filters by account type. Valid values: SIMPLE (convenience account) and AD (enterprise AD domain account). If this parameter is not specified, no filtering is performed.</p>
         * 
         * <strong>example:</strong>
         * <p>AD</p>
         */
        public Builder userType(String userType) {
            this.putBodyParameter("UserType", userType);
            this.userType = userType;
            return this;
        }

        @Override
        public ListUserInvitationCodesRequest build() {
            return new ListUserInvitationCodesRequest(this);
        } 

    } 

}
