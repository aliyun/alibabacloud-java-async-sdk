// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link ObserveGroupGoldenMetric} extends {@link TeaModel}
 *
 * <p>ObserveGroupGoldenMetric</p>
 */
public class ObserveGroupGoldenMetric extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("aggregation")
    private String aggregation;

    @com.aliyun.core.annotation.NameInMap("id")
    private String id;

    @com.aliyun.core.annotation.NameInMap("intervalSeconds")
    private Long intervalSeconds;

    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("nameEn")
    private String nameEn;

    @com.aliyun.core.annotation.NameInMap("nameZh")
    private String nameZh;

    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("unit")
    private String unit;

    private ObserveGroupGoldenMetric(Builder builder) {
        this.aggregation = builder.aggregation;
        this.id = builder.id;
        this.intervalSeconds = builder.intervalSeconds;
        this.name = builder.name;
        this.nameEn = builder.nameEn;
        this.nameZh = builder.nameZh;
        this.status = builder.status;
        this.unit = builder.unit;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ObserveGroupGoldenMetric create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return aggregation
     */
    public String getAggregation() {
        return this.aggregation;
    }

    /**
     * @return id
     */
    public String getId() {
        return this.id;
    }

    /**
     * @return intervalSeconds
     */
    public Long getIntervalSeconds() {
        return this.intervalSeconds;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return nameEn
     */
    public String getNameEn() {
        return this.nameEn;
    }

    /**
     * @return nameZh
     */
    public String getNameZh() {
        return this.nameZh;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return unit
     */
    public String getUnit() {
        return this.unit;
    }

    public static final class Builder {
        private String aggregation; 
        private String id; 
        private Long intervalSeconds; 
        private String name; 
        private String nameEn; 
        private String nameZh; 
        private String status; 
        private String unit; 

        private Builder() {
        } 

        private Builder(ObserveGroupGoldenMetric model) {
            this.aggregation = model.aggregation;
            this.id = model.id;
            this.intervalSeconds = model.intervalSeconds;
            this.name = model.name;
            this.nameEn = model.nameEn;
            this.nameZh = model.nameZh;
            this.status = model.status;
            this.unit = model.unit;
        } 

        /**
         * <p>聚合方式。</p>
         */
        public Builder aggregation(String aggregation) {
            this.aggregation = aggregation;
            return this;
        }

        /**
         * <p>指标唯一标识。</p>
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * <p>采样周期秒数。</p>
         */
        public Builder intervalSeconds(Long intervalSeconds) {
            this.intervalSeconds = intervalSeconds;
            return this;
        }

        /**
         * <p>指标名。</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>指标英文名称。</p>
         */
        public Builder nameEn(String nameEn) {
            this.nameEn = nameEn;
            return this;
        }

        /**
         * <p>指标中文名称。</p>
         */
        public Builder nameZh(String nameZh) {
            this.nameZh = nameZh;
            return this;
        }

        /**
         * <p>指标可用性。</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>指标单位。</p>
         */
        public Builder unit(String unit) {
            this.unit = unit;
            return this;
        }

        public ObserveGroupGoldenMetric build() {
            return new ObserveGroupGoldenMetric(this);
        } 

    } 

}
