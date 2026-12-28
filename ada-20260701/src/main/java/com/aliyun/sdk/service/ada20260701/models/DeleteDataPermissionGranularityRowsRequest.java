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
 * {@link DeleteDataPermissionGranularityRowsRequest} extends {@link RequestModel}
 *
 * <p>DeleteDataPermissionGranularityRowsRequest</p>
 */
public class DeleteDataPermissionGranularityRowsRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("CustomerUserIds")
    private java.util.List<String> customerUserIds;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("GranularityId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String granularityId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("IntegrationId")
    private String integrationId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Rows")
    private java.util.List<Rows> rows;

    private DeleteDataPermissionGranularityRowsRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.customerUserIds = builder.customerUserIds;
        this.granularityId = builder.granularityId;
        this.integrationId = builder.integrationId;
        this.rows = builder.rows;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteDataPermissionGranularityRowsRequest create() {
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
     * @return customerUserIds
     */
    public java.util.List<String> getCustomerUserIds() {
        return this.customerUserIds;
    }

    /**
     * @return granularityId
     */
    public String getGranularityId() {
        return this.granularityId;
    }

    /**
     * @return integrationId
     */
    public String getIntegrationId() {
        return this.integrationId;
    }

    /**
     * @return rows
     */
    public java.util.List<Rows> getRows() {
        return this.rows;
    }

    public static final class Builder extends Request.Builder<DeleteDataPermissionGranularityRowsRequest, Builder> {
        private String regionId; 
        private java.util.List<String> customerUserIds; 
        private String granularityId; 
        private String integrationId; 
        private java.util.List<Rows> rows; 

        private Builder() {
            super();
        } 

        private Builder(DeleteDataPermissionGranularityRowsRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.customerUserIds = request.customerUserIds;
            this.granularityId = request.granularityId;
            this.integrationId = request.integrationId;
            this.rows = request.rows;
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
         * <p>Optional. A JSON string array. Clears all authorization data for the specified business system user IDs. You must provide at least one of this parameter and Rows.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;emp_001&quot;,&quot;emp_002&quot;]</p>
         */
        public Builder customerUserIds(java.util.List<String> customerUserIds) {
            String customerUserIdsShrink = shrink(customerUserIds, "CustomerUserIds", "json");
            this.putBodyParameter("CustomerUserIds", customerUserIdsShrink);
            this.customerUserIds = customerUserIds;
            return this;
        }

        /**
         * <p>Required. The ID of the target permission granularity.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>dpgran_01j8example001</p>
         */
        public Builder granularityId(String granularityId) {
            this.putBodyParameter("GranularityId", granularityId);
            this.granularityId = granularityId;
            return this;
        }

        /**
         * <p>Optional. If provided, the server additionally verifies the ownership relationship between the permission granularity and the permission integration.</p>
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
         * <p>Optional. A JSON array where each item contains customer_user_id and dimensions. You must provide at least one of this parameter and CustomerUserIds.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;CustomerUserId&quot;:&quot;emp_001&quot;,&quot;Dimensions&quot;:{&quot;region_code&quot;:&quot;华东&quot;,&quot;brand_id&quot;:1001}}]</p>
         */
        public Builder rows(java.util.List<Rows> rows) {
            String rowsShrink = shrink(rows, "Rows", "json");
            this.putBodyParameter("Rows", rowsShrink);
            this.rows = rows;
            return this;
        }

        @Override
        public DeleteDataPermissionGranularityRowsRequest build() {
            return new DeleteDataPermissionGranularityRowsRequest(this);
        } 

    } 

    /**
     * 
     * {@link DeleteDataPermissionGranularityRowsRequest} extends {@link TeaModel}
     *
     * <p>DeleteDataPermissionGranularityRowsRequest</p>
     */
    public static class Rows extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CustomerUserId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String customerUserId;

        @com.aliyun.core.annotation.NameInMap("Dimensions")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.Map<String, ?> dimensions;

        private Rows(Builder builder) {
            this.customerUserId = builder.customerUserId;
            this.dimensions = builder.dimensions;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Rows create() {
            return builder().build();
        }

        /**
         * @return customerUserId
         */
        public String getCustomerUserId() {
            return this.customerUserId;
        }

        /**
         * @return dimensions
         */
        public java.util.Map<String, ?> getDimensions() {
            return this.dimensions;
        }

        public static final class Builder {
            private String customerUserId; 
            private java.util.Map<String, ?> dimensions; 

            private Builder() {
            } 

            private Builder(Rows model) {
                this.customerUserId = model.customerUserId;
                this.dimensions = model.dimensions;
            } 

            /**
             * <p>Required. The ID of the business system user to whom the authorization record to be deleted belongs. The length is 1 to 256 characters.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>emp_001</p>
             */
            public Builder customerUserId(String customerUserId) {
                this.customerUserId = customerUserId;
                return this;
            }

            /**
             * <p>Required. The complete permission dimension key-value pairs corresponding to the authorization record to be deleted.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;region_code&quot;:&quot;华东&quot;,&quot;brand_id&quot;:1001}</p>
             */
            public Builder dimensions(java.util.Map<String, ?> dimensions) {
                this.dimensions = dimensions;
                return this;
            }

            public Rows build() {
                return new Rows(this);
            } 

        } 

    }
}
