// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.emr20210320.models;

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
 * {@link Toleration} extends {@link TeaModel}
 *
 * <p>Toleration</p>
 */
public class Toleration extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Effect")
    private String effect;

    @com.aliyun.core.annotation.NameInMap("Key")
    private String key;

    @com.aliyun.core.annotation.NameInMap("Operator")
    private String operator;

    @com.aliyun.core.annotation.NameInMap("Value")
    private String value;

    private Toleration(Builder builder) {
        this.effect = builder.effect;
        this.key = builder.key;
        this.operator = builder.operator;
        this.value = builder.value;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Toleration create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return effect
     */
    public String getEffect() {
        return this.effect;
    }

    /**
     * @return key
     */
    public String getKey() {
        return this.key;
    }

    /**
     * @return operator
     */
    public String getOperator() {
        return this.operator;
    }

    /**
     * @return value
     */
    public String getValue() {
        return this.value;
    }

    public static final class Builder {
        private String effect; 
        private String key; 
        private String operator; 
        private String value; 

        private Builder() {
        } 

        private Builder(Toleration model) {
            this.effect = model.effect;
            this.key = model.key;
            this.operator = model.operator;
            this.value = model.value;
        } 

        /**
         * <p>The node taint effect to tolerate. For example, NoSchedule indicates that new pods that do not tolerate this taint are not scheduled to the node.</p>
         * 
         * <strong>example:</strong>
         * <p>NoSchedule</p>
         */
        public Builder effect(String effect) {
            this.effect = effect;
            return this;
        }

        /**
         * <p>The key that matches the node taint.</p>
         * 
         * <strong>example:</strong>
         * <p>dedicated</p>
         */
        public Builder key(String key) {
            this.key = key;
            return this;
        }

        /**
         * <p>The matching method for the key and value. For example, Equal indicates matching by key and value.</p>
         * 
         * <strong>example:</strong>
         * <p>Equal</p>
         */
        public Builder operator(String operator) {
            this.operator = operator;
            return this;
        }

        /**
         * <p>The value that matches the node taint.</p>
         * 
         * <strong>example:</strong>
         * <p>stateful</p>
         */
        public Builder value(String value) {
            this.value = value;
            return this;
        }

        public Toleration build() {
            return new Toleration(this);
        } 

    } 

}
