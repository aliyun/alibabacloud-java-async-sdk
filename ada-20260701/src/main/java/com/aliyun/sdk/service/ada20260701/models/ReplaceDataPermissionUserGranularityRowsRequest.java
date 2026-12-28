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
 * {@link ReplaceDataPermissionUserGranularityRowsRequest} extends {@link RequestModel}
 *
 * <p>ReplaceDataPermissionUserGranularityRowsRequest</p>
 */
public class ReplaceDataPermissionUserGranularityRowsRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("CustomerUserId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String customerUserId;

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

    private ReplaceDataPermissionUserGranularityRowsRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.customerUserId = builder.customerUserId;
        this.granularityId = builder.granularityId;
        this.integrationId = builder.integrationId;
        this.rows = builder.rows;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ReplaceDataPermissionUserGranularityRowsRequest create() {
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
     * @return customerUserId
     */
    public String getCustomerUserId() {
        return this.customerUserId;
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

    public static final class Builder extends Request.Builder<ReplaceDataPermissionUserGranularityRowsRequest, Builder> {
        private String regionId; 
        private String customerUserId; 
        private String granularityId; 
        private String integrationId; 
        private java.util.List<Rows> rows; 

        private Builder() {
            super();
        } 

        private Builder(ReplaceDataPermissionUserGranularityRowsRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.customerUserId = request.customerUserId;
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
         * <p>Required. The ID of the business system user whose authorization data is to be overwritten.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>emp_001</p>
         */
        public Builder customerUserId(String customerUserId) {
            this.putBodyParameter("CustomerUserId", customerUserId);
            this.customerUserId = customerUserId;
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
         * <p>Optional. If specified, additionally verifies the ownership relationship between the permission granularity and the permission integration.</p>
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
         * <p>Required. A JSON array that supports 0 to 2,000 rows per request. Each item contains dimensions (a key-value object for each permission dimension) and an optional remark. Passing an empty array clears all authorizations for the user at this granularity.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;Dimensions&quot;:{&quot;region_code&quot;:&quot;华东&quot;,&quot;brand_id&quot;:1001},&quot;Remark&quot;:&quot;华东大区全品牌&quot;}]</p>
         */
        public Builder rows(java.util.List<Rows> rows) {
            String rowsShrink = shrink(rows, "Rows", "json");
            this.putBodyParameter("Rows", rowsShrink);
            this.rows = rows;
            return this;
        }

        @Override
        public ReplaceDataPermissionUserGranularityRowsRequest build() {
            return new ReplaceDataPermissionUserGranularityRowsRequest(this);
        } 

    } 

    /**
     * 
     * {@link ReplaceDataPermissionUserGranularityRowsRequest} extends {@link TeaModel}
     *
     * <p>ReplaceDataPermissionUserGranularityRowsRequest</p>
     */
    public static class Rows extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Dimensions")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.Map<String, ?> dimensions;

        @com.aliyun.core.annotation.NameInMap("Remark")
        private String remark;

        private Rows(Builder builder) {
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
            private java.util.Map<String, ?> dimensions; 
            private String remark; 

            private Builder() {
            } 

            private Builder(Rows model) {
                this.dimensions = model.dimensions;
                this.remark = model.remark;
            } 

            /**
             * <p>Required. Contains all permission dimension codes for the permission granularity and the corresponding authorization values. Text and 64-bit integers are supported.</p>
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
             * <p>Optional. Used for list display and search. It is not used for permission filtering. Maximum length: 256 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>All brands in East China region</p>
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
