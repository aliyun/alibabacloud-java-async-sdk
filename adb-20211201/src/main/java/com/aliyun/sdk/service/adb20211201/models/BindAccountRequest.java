// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.adb20211201.models;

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
 * {@link BindAccountRequest} extends {@link RequestModel}
 *
 * <p>BindAccountRequest</p>
 */
public class BindAccountRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AccountName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String accountName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBClusterId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String DBClusterId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RamUser")
    private String ramUser;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RamUserList")
    private java.util.List<String> ramUserList;

    private BindAccountRequest(Builder builder) {
        super(builder);
        this.accountName = builder.accountName;
        this.DBClusterId = builder.DBClusterId;
        this.ramUser = builder.ramUser;
        this.ramUserList = builder.ramUserList;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BindAccountRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accountName
     */
    public String getAccountName() {
        return this.accountName;
    }

    /**
     * @return DBClusterId
     */
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    /**
     * @return ramUser
     */
    public String getRamUser() {
        return this.ramUser;
    }

    /**
     * @return ramUserList
     */
    public java.util.List<String> getRamUserList() {
        return this.ramUserList;
    }

    public static final class Builder extends Request.Builder<BindAccountRequest, Builder> {
        private String accountName; 
        private String DBClusterId; 
        private String ramUser; 
        private java.util.List<String> ramUserList; 

        private Builder() {
            super();
        } 

        private Builder(BindAccountRequest request) {
            super(request);
            this.accountName = request.accountName;
            this.DBClusterId = request.DBClusterId;
            this.ramUser = request.ramUser;
            this.ramUserList = request.ramUserList;
        } 

        /**
         * <p>The standard database account.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>test_accout</p>
         */
        public Builder accountName(String accountName) {
            this.putQueryParameter("AccountName", accountName);
            this.accountName = accountName;
            return this;
        }

        /**
         * <p>&lt;props=&quot;china&quot;&gt;The cluster ID of the Enterprise Edition, Basic Edition, or Data Lakehouse Edition.
         * &lt;props=&quot;intl&quot;&gt;The cluster ID of the Data Lakehouse Edition.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>amv-wz99d9nh532****</p>
         */
        public Builder DBClusterId(String DBClusterId) {
            this.putQueryParameter("DBClusterId", DBClusterId);
            this.DBClusterId = DBClusterId;
            return this;
        }

        /**
         * <p>The ID of the Alibaba Cloud RAM user to associate.</p>
         * 
         * <strong>example:</strong>
         * <p>1444832459****</p>
         */
        public Builder ramUser(String ramUser) {
            this.putQueryParameter("RamUser", ramUser);
            this.ramUser = ramUser;
            return this;
        }

        /**
         * <p>The list of IDs of the Alibaba Cloud RAM users to associate. Currently, only one RAM user can be associated. If you specify this parameter, the RamUser parameter does not take effect.</p>
         */
        public Builder ramUserList(java.util.List<String> ramUserList) {
            String ramUserListShrink = shrink(ramUserList, "RamUserList", "json");
            this.putQueryParameter("RamUserList", ramUserListShrink);
            this.ramUserList = ramUserList;
            return this;
        }

        @Override
        public BindAccountRequest build() {
            return new BindAccountRequest(this);
        } 

    } 

}
