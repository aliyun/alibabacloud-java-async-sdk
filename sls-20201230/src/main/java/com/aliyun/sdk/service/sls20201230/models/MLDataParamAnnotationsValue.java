// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link MLDataParamAnnotationsValue} extends {@link TeaModel}
 *
 * <p>MLDataParamAnnotationsValue</p>
 */
public class MLDataParamAnnotationsValue extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("annotatedBy")
    private String annotatedBy;

    @com.aliyun.core.annotation.NameInMap("updateTime")
    private Long updateTime;

    @com.aliyun.core.annotation.NameInMap("results")
    private java.util.List<java.util.Map<String, String>> results;

    private MLDataParamAnnotationsValue(Builder builder) {
        this.annotatedBy = builder.annotatedBy;
        this.updateTime = builder.updateTime;
        this.results = builder.results;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static MLDataParamAnnotationsValue create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return annotatedBy
     */
    public String getAnnotatedBy() {
        return this.annotatedBy;
    }

    /**
     * @return updateTime
     */
    public Long getUpdateTime() {
        return this.updateTime;
    }

    /**
     * @return results
     */
    public java.util.List<java.util.Map<String, String>> getResults() {
        return this.results;
    }

    public static final class Builder {
        private String annotatedBy; 
        private Long updateTime; 
        private java.util.List<java.util.Map<String, String>> results; 

        private Builder() {
        } 

        private Builder(MLDataParamAnnotationsValue model) {
            this.annotatedBy = model.annotatedBy;
            this.updateTime = model.updateTime;
            this.results = model.results;
        } 

        /**
         * <p>The aliuid of the annotator.</p>
         * 
         * <strong>example:</strong>
         * <p>3423423543524523412</p>
         */
        public Builder annotatedBy(String annotatedBy) {
            this.annotatedBy = annotatedBy;
            return this;
        }

        /**
         * <p>The update timestamp.</p>
         * 
         * <strong>example:</strong>
         * <p>1694761550</p>
         */
        public Builder updateTime(Long updateTime) {
            this.updateTime = updateTime;
            return this;
        }

        /**
         * <p>The annotation results.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;result&quot;: &quot;SPIKE_UP_TYPE&quot;}]</p>
         */
        public Builder results(java.util.List<java.util.Map<String, String>> results) {
            this.results = results;
            return this;
        }

        public MLDataParamAnnotationsValue build() {
            return new MLDataParamAnnotationsValue(this);
        } 

    } 

}
