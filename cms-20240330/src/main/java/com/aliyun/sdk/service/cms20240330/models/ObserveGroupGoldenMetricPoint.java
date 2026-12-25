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
 * {@link ObserveGroupGoldenMetricPoint} extends {@link TeaModel}
 *
 * <p>ObserveGroupGoldenMetricPoint</p>
 */
public class ObserveGroupGoldenMetricPoint extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("covered")
    private Integer covered;

    @com.aliyun.core.annotation.NameInMap("members")
    private Integer members;

    @com.aliyun.core.annotation.NameInMap("time")
    private Long time;

    @com.aliyun.core.annotation.NameInMap("value")
    private Double value;

    private ObserveGroupGoldenMetricPoint(Builder builder) {
        this.covered = builder.covered;
        this.members = builder.members;
        this.time = builder.time;
        this.value = builder.value;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ObserveGroupGoldenMetricPoint create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return covered
     */
    public Integer getCovered() {
        return this.covered;
    }

    /**
     * @return members
     */
    public Integer getMembers() {
        return this.members;
    }

    /**
     * @return time
     */
    public Long getTime() {
        return this.time;
    }

    /**
     * @return value
     */
    public Double getValue() {
        return this.value;
    }

    public static final class Builder {
        private Integer covered; 
        private Integer members; 
        private Long time; 
        private Double value; 

        private Builder() {
        } 

        private Builder(ObserveGroupGoldenMetricPoint model) {
            this.covered = model.covered;
            this.members = model.members;
            this.time = model.time;
            this.value = model.value;
        } 

        /**
         * <p>有样本的成员数量。</p>
         */
        public Builder covered(Integer covered) {
            this.covered = covered;
            return this;
        }

        /**
         * <p>成员数量。</p>
         */
        public Builder members(Integer members) {
            this.members = members;
            return this;
        }

        /**
         * <p>样本的 Unix 毫秒时间戳。</p>
         */
        public Builder time(Long time) {
            this.time = time;
            return this;
        }

        /**
         * <p>指标样本值。</p>
         */
        public Builder value(Double value) {
            this.value = value;
            return this;
        }

        public ObserveGroupGoldenMetricPoint build() {
            return new ObserveGroupGoldenMetricPoint(this);
        } 

    } 

}
