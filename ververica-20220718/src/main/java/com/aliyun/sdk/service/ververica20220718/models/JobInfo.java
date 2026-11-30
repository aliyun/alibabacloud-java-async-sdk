// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ververica20220718.models;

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
 * {@link JobInfo} extends {@link TeaModel}
 *
 * <p>JobInfo</p>
 */
public class JobInfo extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("id")
    private String id;

    @com.aliyun.core.annotation.NameInMap("properties")
    private java.util.Map<String, ?> properties;

    private JobInfo(Builder builder) {
        this.id = builder.id;
        this.properties = builder.properties;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static JobInfo create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return id
     */
    public String getId() {
        return this.id;
    }

    /**
     * @return properties
     */
    public java.util.Map<String, ?> getProperties() {
        return this.properties;
    }

    public static final class Builder {
        private String id; 
        private java.util.Map<String, ?> properties; 

        private Builder() {
        } 

        private Builder(JobInfo model) {
            this.id = model.id;
            this.properties = model.properties;
        } 

        /**
         * <p>The job instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>664cc64d-5dea-4ad3-9ee4-8432a874****</p>
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * <p>The job details.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;id:xxx&quot;,&quot;createTime:v&quot;}</p>
         */
        public Builder properties(java.util.Map<String, ?> properties) {
            this.properties = properties;
            return this;
        }

        public JobInfo build() {
            return new JobInfo(this);
        } 

    } 

}
