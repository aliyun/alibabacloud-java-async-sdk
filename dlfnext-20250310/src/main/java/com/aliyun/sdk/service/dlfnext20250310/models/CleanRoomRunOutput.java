// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dlfnext20250310.models;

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
 * {@link CleanRoomRunOutput} extends {@link TeaModel}
 *
 * <p>CleanRoomRunOutput</p>
 */
public class CleanRoomRunOutput extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("delivery")
    private CleanRoomOutputDelivery delivery;

    @com.aliyun.core.annotation.NameInMap("publishedAt")
    private Long publishedAt;

    @com.aliyun.core.annotation.NameInMap("recordCount")
    private Long recordCount;

    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("tableName")
    private String tableName;

    private CleanRoomRunOutput(Builder builder) {
        this.delivery = builder.delivery;
        this.publishedAt = builder.publishedAt;
        this.recordCount = builder.recordCount;
        this.status = builder.status;
        this.tableName = builder.tableName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CleanRoomRunOutput create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return delivery
     */
    public CleanRoomOutputDelivery getDelivery() {
        return this.delivery;
    }

    /**
     * @return publishedAt
     */
    public Long getPublishedAt() {
        return this.publishedAt;
    }

    /**
     * @return recordCount
     */
    public Long getRecordCount() {
        return this.recordCount;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return tableName
     */
    public String getTableName() {
        return this.tableName;
    }

    public static final class Builder {
        private CleanRoomOutputDelivery delivery; 
        private Long publishedAt; 
        private Long recordCount; 
        private String status; 
        private String tableName; 

        private Builder() {
        } 

        private Builder(CleanRoomRunOutput model) {
            this.delivery = model.delivery;
            this.publishedAt = model.publishedAt;
            this.recordCount = model.recordCount;
            this.status = model.status;
            this.tableName = model.tableName;
        } 

        /**
         * <p>The physical location information of the result table in the target Paimon database of the creator. This information is returned only when the status is PUBLISHED and the caller is the creator of the Clean Room.</p>
         */
        public Builder delivery(CleanRoomOutputDelivery delivery) {
            this.delivery = delivery;
            return this;
        }

        /**
         * <p>The publish time of the output table as a UNIX timestamp in milliseconds. This field is empty if the table is not published.</p>
         * 
         * <strong>example:</strong>
         * <p>1735689715000</p>
         */
        public Builder publishedAt(Long publishedAt) {
            this.publishedAt = publishedAt;
            return this;
        }

        /**
         * <p>The total number of rows in the output results that are written and passed validation.</p>
         * 
         * <strong>example:</strong>
         * <p>128</p>
         */
        public Builder recordCount(Long recordCount) {
            this.recordCount = recordCount;
            return this;
        }

        /**
         * <p>The publish status of the output table. Valid values: PUBLISHED (passed validation and published) and REJECTED (rejected due to validation failures such as row count).</p>
         * 
         * <strong>example:</strong>
         * <p>PUBLISHED</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The logical output table name declared in the analysis definition.</p>
         * 
         * <strong>example:</strong>
         * <p>overlap_summary</p>
         */
        public Builder tableName(String tableName) {
            this.tableName = tableName;
            return this;
        }

        public CleanRoomRunOutput build() {
            return new CleanRoomRunOutput(this);
        } 

    } 

}
