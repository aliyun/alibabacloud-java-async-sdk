// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link CreateLivyServerRequest} extends {@link RequestModel}
 *
 * <p>CreateLivyServerRequest</p>
 */
public class CreateLivyServerRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("config")
    private java.util.Map<String, String> config;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("projectName")
    private String projectName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("quotaNickName")
    private String quotaNickName;

    private CreateLivyServerRequest(Builder builder) {
        super(builder);
        this.config = builder.config;
        this.name = builder.name;
        this.projectName = builder.projectName;
        this.quotaNickName = builder.quotaNickName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateLivyServerRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return config
     */
    public java.util.Map<String, String> getConfig() {
        return this.config;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return projectName
     */
    public String getProjectName() {
        return this.projectName;
    }

    /**
     * @return quotaNickName
     */
    public String getQuotaNickName() {
        return this.quotaNickName;
    }

    public static final class Builder extends Request.Builder<CreateLivyServerRequest, Builder> {
        private java.util.Map<String, String> config; 
        private String name; 
        private String projectName; 
        private String quotaNickName; 

        private Builder() {
            super();
        } 

        private Builder(CreateLivyServerRequest request) {
            super(request);
            this.config = request.config;
            this.name = request.name;
            this.projectName = request.projectName;
            this.quotaNickName = request.quotaNickName;
        } 

        /**
         * <p>The runtime configuration of the Livy server. Both keys and values are strings.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;livy.server.spark.total.capacity&quot;:&quot;50&quot;}</p>
         */
        public Builder config(java.util.Map<String, String> config) {
            this.putBodyParameter("config", config);
            this.config = config;
            return this;
        }

        /**
         * <p>The name of the Livy server. The name must be unique within the same user and can contain letters, digits, underscores (_), and hyphens (-).</p>
         * 
         * <strong>example:</strong>
         * <p>livy-demo</p>
         */
        public Builder name(String name) {
            this.putBodyParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The name of the MaxCompute project to which the Livy server belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>spark_demo_project</p>
         */
        public Builder projectName(String projectName) {
            this.putBodyParameter("projectName", projectName);
            this.projectName = projectName;
            return this;
        }

        /**
         * <p>The name of the MaxCompute compute quota used by the Livy server.</p>
         * 
         * <strong>example:</strong>
         * <p>spark_demo_quota</p>
         */
        public Builder quotaNickName(String quotaNickName) {
            this.putBodyParameter("quotaNickName", quotaNickName);
            this.quotaNickName = quotaNickName;
            return this;
        }

        @Override
        public CreateLivyServerRequest build() {
            return new CreateLivyServerRequest(this);
        } 

    } 

}
