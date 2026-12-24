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
         * <p>结果表在创建者目标 Paimon 库中的物理定位信息，仅在 status 为 PUBLISHED 且调用方为 Clean Room 创建者时返回。</p>
         */
        public Builder delivery(CleanRoomOutputDelivery delivery) {
            this.delivery = delivery;
            return this;
        }

        /**
         * <p>输出表发布时间，Unix 毫秒时间戳，未发布时为空。</p>
         * 
         * <strong>example:</strong>
         * <p>1735689715000</p>
         */
        public Builder publishedAt(Long publishedAt) {
            this.publishedAt = publishedAt;
            return this;
        }

        /**
         * <p>实际写入并校验通过的输出结果总行数。</p>
         * 
         * <strong>example:</strong>
         * <p>128</p>
         */
        public Builder recordCount(Long recordCount) {
            this.recordCount = recordCount;
            return this;
        }

        /**
         * <p>输出表发布状态，取值：PUBLISHED（校验通过并已发布）、REJECTED（未通过行数等校验被拒绝）。</p>
         * 
         * <strong>example:</strong>
         * <p>PUBLISHED</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>分析定义中声明的逻辑输出表名。</p>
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
