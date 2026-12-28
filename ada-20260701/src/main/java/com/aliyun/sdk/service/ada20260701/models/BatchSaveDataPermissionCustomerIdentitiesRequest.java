// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ada20260701.models;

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
 * {@link BatchSaveDataPermissionCustomerIdentitiesRequest} extends {@link RequestModel}
 *
 * <p>BatchSaveDataPermissionCustomerIdentitiesRequest</p>
 */
public class BatchSaveDataPermissionCustomerIdentitiesRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Bindings")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<Bindings> bindings;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ConnectorId")
    private String connectorId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("IntegrationId")
    private String integrationId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("UserSourceId")
    private String userSourceId;

    private BatchSaveDataPermissionCustomerIdentitiesRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.bindings = builder.bindings;
        this.connectorId = builder.connectorId;
        this.integrationId = builder.integrationId;
        this.userSourceId = builder.userSourceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BatchSaveDataPermissionCustomerIdentitiesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return bindings
     */
    public java.util.List<Bindings> getBindings() {
        return this.bindings;
    }

    /**
     * @return connectorId
     */
    public String getConnectorId() {
        return this.connectorId;
    }

    /**
     * @return integrationId
     */
    public String getIntegrationId() {
        return this.integrationId;
    }

    /**
     * @return userSourceId
     */
    public String getUserSourceId() {
        return this.userSourceId;
    }

    public static final class Builder extends Request.Builder<BatchSaveDataPermissionCustomerIdentitiesRequest, Builder> {
        private String regionId; 
        private java.util.List<Bindings> bindings; 
        private String connectorId; 
        private String integrationId; 
        private String userSourceId; 

        private Builder() {
            super();
        } 

        private Builder(BatchSaveDataPermissionCustomerIdentitiesRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.bindings = request.bindings;
            this.connectorId = request.connectorId;
            this.integrationId = request.integrationId;
            this.userSourceId = request.userSourceId;
        } 

        /**
         * <p>This parameter is required.</p>
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The identity mapping list. This parameter is required and must be a JSON array containing 1 to 500 items. Each item includes principal_type, principal_id, and customer_user_id. An empty string for customer_user_id indicates that the binding is cleared.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;EmployeeId&quot;:&quot;084102&quot;,&quot;CustomerUserId&quot;:&quot;emp_001&quot;},{&quot;Email&quot;:&quot;<a href="mailto:lisi@example.com">lisi@example.com</a>&quot;,&quot;CustomerUserId&quot;:&quot;emp_002&quot;}]</p>
         */
        public Builder bindings(java.util.List<Bindings> bindings) {
            String bindingsShrink = shrink(bindings, "Bindings", "json");
            this.putBodyParameter("Bindings", bindingsShrink);
            this.bindings = bindings;
            return this;
        }

        /**
         * <p>The connector ID. Specify either this parameter or IntegrationId.</p>
         * 
         * <strong>example:</strong>
         * <p>conn_01j8example001</p>
         */
        public Builder connectorId(String connectorId) {
            this.putBodyParameter("ConnectorId", connectorId);
            this.connectorId = connectorId;
            return this;
        }

        /**
         * <p>The permission integration ID. Specify either this parameter or ConnectorId.</p>
         * 
         * <strong>example:</strong>
         * <p>dpint_01j8example001</p>
         */
        public Builder integrationId(String integrationId) {
            this.putBodyParameter("IntegrationId", integrationId);
            this.integrationId = integrationId;
            return this;
        }

        /**
         * <p>The business identity system ID. This parameter is optional. If omitted, the default business identity system of the current database is used.</p>
         * 
         * <strong>example:</strong>
         * <p>dpus_01j8example001</p>
         */
        public Builder userSourceId(String userSourceId) {
            this.putBodyParameter("UserSourceId", userSourceId);
            this.userSourceId = userSourceId;
            return this;
        }

        @Override
        public BatchSaveDataPermissionCustomerIdentitiesRequest build() {
            return new BatchSaveDataPermissionCustomerIdentitiesRequest(this);
        } 

    } 

    /**
     * 
     * {@link BatchSaveDataPermissionCustomerIdentitiesRequest} extends {@link TeaModel}
     *
     * <p>BatchSaveDataPermissionCustomerIdentitiesRequest</p>
     */
    public static class Bindings extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CustomerUserId")
        private String customerUserId;

        @com.aliyun.core.annotation.NameInMap("Email")
        private String email;

        @com.aliyun.core.annotation.NameInMap("EmployeeId")
        private String employeeId;

        @com.aliyun.core.annotation.NameInMap("PrincipalId")
        private String principalId;

        @com.aliyun.core.annotation.NameInMap("PrincipalType")
        private String principalType;

        private Bindings(Builder builder) {
            this.customerUserId = builder.customerUserId;
            this.email = builder.email;
            this.employeeId = builder.employeeId;
            this.principalId = builder.principalId;
            this.principalType = builder.principalType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Bindings create() {
            return builder().build();
        }

        /**
         * @return customerUserId
         */
        public String getCustomerUserId() {
            return this.customerUserId;
        }

        /**
         * @return email
         */
        public String getEmail() {
            return this.email;
        }

        /**
         * @return employeeId
         */
        public String getEmployeeId() {
            return this.employeeId;
        }

        /**
         * @return principalId
         */
        public String getPrincipalId() {
            return this.principalId;
        }

        /**
         * @return principalType
         */
        public String getPrincipalType() {
            return this.principalType;
        }

        public static final class Builder {
            private String customerUserId; 
            private String email; 
            private String employeeId; 
            private String principalId; 
            private String principalType; 

            private Builder() {
            } 

            private Builder(Bindings model) {
                this.customerUserId = model.customerUserId;
                this.email = model.email;
                this.employeeId = model.employeeId;
                this.principalId = model.principalId;
                this.principalType = model.principalType;
            } 

            /**
             * <p>The business system user ID. The user ID in the target business system. In MaxCompute or DLF scenarios, you can pass the execution RAM role name or ARN. If this parameter is omitted or an empty string is passed, the binding is cleared.</p>
             * 
             * <strong>example:</strong>
             * <p>emp_001</p>
             */
            public Builder customerUserId(String customerUserId) {
                this.customerUserId = customerUserId;
                return this;
            }

            /**
             * <p>The enterprise email address. Specify exactly one of this parameter, EmployeeId, or PrincipalId. Identifies the member by the unique enterprise email address associated within the tenant.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="mailto:zhangsan@example.com">zhangsan@example.com</a></p>
             */
            public Builder email(String email) {
                this.email = email;
                return this;
            }

            /**
             * <p>The enterprise employee ID. Specify exactly one of this parameter, Email, or PrincipalId. Identifies the member by the unique enterprise employee ID associated within the tenant.</p>
             * 
             * <strong>example:</strong>
             * <p>084102</p>
             */
            public Builder employeeId(String employeeId) {
                this.employeeId = employeeId;
                return this;
            }

            /**
             * <p>The principal ID. Specify exactly one of this parameter, EmployeeId, or Email. This parameter serves as the ultimate fallback identifier. It represents the stable principal_id of the member in ADA or the Alibaba Cloud RAM principal ID.</p>
             * 
             * <strong>example:</strong>
             * <p>ada-1000000000000001</p>
             */
            public Builder principalId(String principalId) {
                this.principalId = principalId;
                return this;
            }

            /**
             * <p>The principal type. This parameter is optional. Default value: User. Valid values: User and RamRole. RamRole can only be used with PrincipalId.</p>
             * 
             * <strong>example:</strong>
             * <p>User</p>
             */
            public Builder principalType(String principalType) {
                this.principalType = principalType;
                return this;
            }

            public Bindings build() {
                return new Bindings(this);
            } 

        } 

    }
}
