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
 * {@link ReplaceDataPermissionUserGranularityRowsResponseBody} extends {@link TeaModel}
 *
 * <p>ReplaceDataPermissionUserGranularityRowsResponseBody</p>
 */
public class ReplaceDataPermissionUserGranularityRowsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AddedCount")
    private Integer addedCount;

    @com.aliyun.core.annotation.NameInMap("CurrentRowCount")
    private Integer currentRowCount;

    @com.aliyun.core.annotation.NameInMap("CustomerUserId")
    private String customerUserId;

    @com.aliyun.core.annotation.NameInMap("GranularityId")
    private String granularityId;

    @com.aliyun.core.annotation.NameInMap("PreviousRowCount")
    private Integer previousRowCount;

    @com.aliyun.core.annotation.NameInMap("RemovedCount")
    private Integer removedCount;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private ReplaceDataPermissionUserGranularityRowsResponseBody(Builder builder) {
        this.addedCount = builder.addedCount;
        this.currentRowCount = builder.currentRowCount;
        this.customerUserId = builder.customerUserId;
        this.granularityId = builder.granularityId;
        this.previousRowCount = builder.previousRowCount;
        this.removedCount = builder.removedCount;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ReplaceDataPermissionUserGranularityRowsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return addedCount
     */
    public Integer getAddedCount() {
        return this.addedCount;
    }

    /**
     * @return currentRowCount
     */
    public Integer getCurrentRowCount() {
        return this.currentRowCount;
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
     * @return previousRowCount
     */
    public Integer getPreviousRowCount() {
        return this.previousRowCount;
    }

    /**
     * @return removedCount
     */
    public Integer getRemovedCount() {
        return this.removedCount;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private Integer addedCount; 
        private Integer currentRowCount; 
        private String customerUserId; 
        private String granularityId; 
        private Integer previousRowCount; 
        private Integer removedCount; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(ReplaceDataPermissionUserGranularityRowsResponseBody model) {
            this.addedCount = model.addedCount;
            this.currentRowCount = model.currentRowCount;
            this.customerUserId = model.customerUserId;
            this.granularityId = model.granularityId;
            this.previousRowCount = model.previousRowCount;
            this.removedCount = model.removedCount;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The number of authorization rows added in this overwrite operation compared to the original set.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder addedCount(Integer addedCount) {
            this.addedCount = addedCount;
            return this;
        }

        /**
         * <p>The number of authorization rows for the user at this granularity after the overwrite operation.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder currentRowCount(Integer currentRowCount) {
            this.currentRowCount = currentRowCount;
            return this;
        }

        /**
         * <p>The ID of the business system user corresponding to this overwrite operation.</p>
         * 
         * <strong>example:</strong>
         * <p>emp_001</p>
         */
        public Builder customerUserId(String customerUserId) {
            this.customerUserId = customerUserId;
            return this;
        }

        /**
         * <p>The unique identifier of the permission granularity corresponding to this overwrite operation.</p>
         * 
         * <strong>example:</strong>
         * <p>dpgran_01j8example001</p>
         */
        public Builder granularityId(String granularityId) {
            this.granularityId = granularityId;
            return this;
        }

        /**
         * <p>The number of authorization rows for the user at this granularity before the overwrite operation.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder previousRowCount(Integer previousRowCount) {
            this.previousRowCount = previousRowCount;
            return this;
        }

        /**
         * <p>The number of authorization rows removed in this overwrite operation compared to the original set.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder removedCount(Integer removedCount) {
            this.removedCount = removedCount;
            return this;
        }

        /**
         * <p>The unique identifier of the request. It is used to associate the request with server logs.</p>
         * 
         * <strong>example:</strong>
         * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful. A value of true indicates success. If the request fails, an error response is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public ReplaceDataPermissionUserGranularityRowsResponseBody build() {
            return new ReplaceDataPermissionUserGranularityRowsResponseBody(this);
        } 

    } 

}
