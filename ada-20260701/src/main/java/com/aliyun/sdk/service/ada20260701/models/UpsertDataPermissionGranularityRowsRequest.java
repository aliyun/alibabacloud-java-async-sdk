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
 * {@link UpsertDataPermissionGranularityRowsRequest} extends {@link RequestModel}
 *
 * <p>UpsertDataPermissionGranularityRowsRequest</p>
 */
public class UpsertDataPermissionGranularityRowsRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("GranularityId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String granularityId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("IntegrationId")
    private String integrationId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Rows")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<Rows> rows;

    private UpsertDataPermissionGranularityRowsRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.granularityId = builder.granularityId;
        this.integrationId = builder.integrationId;
        this.rows = builder.rows;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpsertDataPermissionGranularityRowsRequest create() {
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

    public static final class Builder extends Request.Builder<UpsertDataPermissionGranularityRowsRequest, Builder> {
        private String regionId; 
        private String granularityId; 
        private String integrationId; 
        private java.util.List<Rows> rows; 

        private Builder() {
            super();
        } 

        private Builder(UpsertDataPermissionGranularityRowsRequest request) {
            super(request);
            this.regionId = request.regionId;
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
         * <p>The ID of the target permission granularity. This parameter is required.</p>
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
         * <p>The ID of the permission integration. This parameter is optional. If specified, the server additionally verifies the ownership relationship between the permission granularity and the permission integration.</p>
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
         * <p>The JSON array of authorization data rows to be written. This parameter is required. A single request supports 1 to 1,000 rows. Each item includes the customer user ID, dimensions (the key-value object for permission dimensions), and an optional remark.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;CustomerUserId&quot;:&quot;emp_001&quot;,&quot;Dimensions&quot;:{&quot;region_code&quot;:&quot;华东&quot;,&quot;brand_id&quot;:1001},&quot;Remark&quot;:&quot;华东大区门店授权&quot;}]</p>
         */
        public Builder rows(java.util.List<Rows> rows) {
            String rowsShrink = shrink(rows, "Rows", "json");
            this.putBodyParameter("Rows", rowsShrink);
            this.rows = rows;
            return this;
        }

        @Override
        public UpsertDataPermissionGranularityRowsRequest build() {
            return new UpsertDataPermissionGranularityRowsRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpsertDataPermissionGranularityRowsRequest} extends {@link TeaModel}
     *
     * <p>UpsertDataPermissionGranularityRowsRequest</p>
     */
    public static class Rows extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CustomerUserId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String customerUserId;

        @com.aliyun.core.annotation.NameInMap("Dimensions")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.Map<String, ?> dimensions;

        @com.aliyun.core.annotation.NameInMap("Remark")
        private String remark;

        private Rows(Builder builder) {
            this.customerUserId = builder.customerUserId;
            this.dimensions = builder.dimensions;
            this.remark = builder.remark;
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

        /**
         * @return remark
         */
        public String getRemark() {
            return this.remark;
        }

        public static final class Builder {
            private String customerUserId; 
            private java.util.Map<String, ?> dimensions; 
            private String remark; 

            private Builder() {
            } 

            private Builder(Rows model) {
                this.customerUserId = model.customerUserId;
                this.dimensions = model.dimensions;
                this.remark = model.remark;
            } 

            /**
             * <p>The user identifier in the business system. This parameter is required. The value must be 1 to 256 characters in length.</p>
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
             * <p>The key-value object for permission dimensions. This parameter is required. It contains all permission dimension codes for the permission granularity and the corresponding authorization values. Text and 64-bit integers are supported.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;region_code&quot;:&quot;华东&quot;,&quot;brand_id&quot;:1001}</p>
             */
            public Builder dimensions(java.util.Map<String, ?> dimensions) {
                this.dimensions = dimensions;
                return this;
            }

            /**
             * <p>The remark. This parameter is optional. It is used for list display and search positioning, and does not participate in permission filtering. The value can be up to 256 characters in length.</p>
             * 
             * <strong>example:</strong>
             * <p>Store authorization for the East China region</p>
             */
            public Builder remark(String remark) {
                this.remark = remark;
                return this;
            }

            public Rows build() {
                return new Rows(this);
            } 

        } 

    }
}
