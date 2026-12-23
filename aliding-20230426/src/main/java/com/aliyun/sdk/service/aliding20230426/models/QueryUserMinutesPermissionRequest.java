// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.aliding20230426.models;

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
 * {@link QueryUserMinutesPermissionRequest} extends {@link RequestModel}
 *
 * <p>QueryUserMinutesPermissionRequest</p>
 */
public class QueryUserMinutesPermissionRequest extends Request {
    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("AccountContext")
    private AccountContext accountContext;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("TenantContext")
    private TenantContext tenantContext;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("staffId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String staffId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("taskUuid")
    @com.aliyun.core.annotation.Validation(required = true)
    private String taskUuid;

    private QueryUserMinutesPermissionRequest(Builder builder) {
        super(builder);
        this.accountContext = builder.accountContext;
        this.tenantContext = builder.tenantContext;
        this.staffId = builder.staffId;
        this.taskUuid = builder.taskUuid;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QueryUserMinutesPermissionRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accountContext
     */
    public AccountContext getAccountContext() {
        return this.accountContext;
    }

    /**
     * @return tenantContext
     */
    public TenantContext getTenantContext() {
        return this.tenantContext;
    }

    /**
     * @return staffId
     */
    public String getStaffId() {
        return this.staffId;
    }

    /**
     * @return taskUuid
     */
    public String getTaskUuid() {
        return this.taskUuid;
    }

    public static final class Builder extends Request.Builder<QueryUserMinutesPermissionRequest, Builder> {
        private AccountContext accountContext; 
        private TenantContext tenantContext; 
        private String staffId; 
        private String taskUuid; 

        private Builder() {
            super();
        } 

        private Builder(QueryUserMinutesPermissionRequest request) {
            super(request);
            this.accountContext = request.accountContext;
            this.tenantContext = request.tenantContext;
            this.staffId = request.staffId;
            this.taskUuid = request.taskUuid;
        } 

        /**
         * AccountContext.
         */
        public Builder accountContext(AccountContext accountContext) {
            String accountContextShrink = shrink(accountContext, "AccountContext", "json");
            this.putHeaderParameter("AccountContext", accountContextShrink);
            this.accountContext = accountContext;
            return this;
        }

        /**
         * TenantContext.
         */
        public Builder tenantContext(TenantContext tenantContext) {
            String tenantContextShrink = shrink(tenantContext, "TenantContext", "json");
            this.putBodyParameter("TenantContext", tenantContextShrink);
            this.tenantContext = tenantContext;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>352519</p>
         */
        public Builder staffId(String staffId) {
            this.putBodyParameter("staffId", staffId);
            this.staffId = staffId;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>76327569xxxxxxx3633305f35</p>
         */
        public Builder taskUuid(String taskUuid) {
            this.putBodyParameter("taskUuid", taskUuid);
            this.taskUuid = taskUuid;
            return this;
        }

        @Override
        public QueryUserMinutesPermissionRequest build() {
            return new QueryUserMinutesPermissionRequest(this);
        } 

    } 

    /**
     * 
     * {@link QueryUserMinutesPermissionRequest} extends {@link TeaModel}
     *
     * <p>QueryUserMinutesPermissionRequest</p>
     */
    public static class AccountContext extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("accountId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String accountId;

        private AccountContext(Builder builder) {
            this.accountId = builder.accountId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AccountContext create() {
            return builder().build();
        }

        /**
         * @return accountId
         */
        public String getAccountId() {
            return this.accountId;
        }

        public static final class Builder {
            private String accountId; 

            private Builder() {
            } 

            private Builder(AccountContext model) {
                this.accountId = model.accountId;
            } 

            /**
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>012345</p>
             */
            public Builder accountId(String accountId) {
                this.accountId = accountId;
                return this;
            }

            public AccountContext build() {
                return new AccountContext(this);
            } 

        } 

    }
    /**
     * 
     * {@link QueryUserMinutesPermissionRequest} extends {@link TeaModel}
     *
     * <p>QueryUserMinutesPermissionRequest</p>
     */
    public static class TenantContext extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("tenantId")
        private String tenantId;

        private TenantContext(Builder builder) {
            this.tenantId = builder.tenantId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TenantContext create() {
            return builder().build();
        }

        /**
         * @return tenantId
         */
        public String getTenantId() {
            return this.tenantId;
        }

        public static final class Builder {
            private String tenantId; 

            private Builder() {
            } 

            private Builder(TenantContext model) {
                this.tenantId = model.tenantId;
            } 

            /**
             * tenantId.
             */
            public Builder tenantId(String tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            public TenantContext build() {
                return new TenantContext(this);
            } 

        } 

    }
}
