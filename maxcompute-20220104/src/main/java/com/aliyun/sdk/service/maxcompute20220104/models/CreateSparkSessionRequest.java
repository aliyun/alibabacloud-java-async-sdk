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
 * {@link CreateSparkSessionRequest} extends {@link RequestModel}
 *
 * <p>CreateSparkSessionRequest</p>
 */
public class CreateSparkSessionRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("livyConfig")
    private java.util.Map<String, String> livyConfig;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("livyName")
    private String livyName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("projectName")
    private String projectName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("quotaNickName")
    private String quotaNickName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("sparkConfig")
    private String sparkConfig;

    private CreateSparkSessionRequest(Builder builder) {
        super(builder);
        this.livyConfig = builder.livyConfig;
        this.livyName = builder.livyName;
        this.projectName = builder.projectName;
        this.quotaNickName = builder.quotaNickName;
        this.sparkConfig = builder.sparkConfig;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateSparkSessionRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return livyConfig
     */
    public java.util.Map<String, String> getLivyConfig() {
        return this.livyConfig;
    }

    /**
     * @return livyName
     */
    public String getLivyName() {
        return this.livyName;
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

    /**
     * @return sparkConfig
     */
    public String getSparkConfig() {
        return this.sparkConfig;
    }

    public static final class Builder extends Request.Builder<CreateSparkSessionRequest, Builder> {
        private java.util.Map<String, String> livyConfig; 
        private String livyName; 
        private String projectName; 
        private String quotaNickName; 
        private String sparkConfig; 

        private Builder() {
            super();
        } 

        private Builder(CreateSparkSessionRequest request) {
            super(request);
            this.livyConfig = request.livyConfig;
            this.livyName = request.livyName;
            this.projectName = request.projectName;
            this.quotaNickName = request.quotaNickName;
            this.sparkConfig = request.sparkConfig;
        } 

        /**
         * <p>The Livy server configuration used to match or create a Livy server. Both keys and values are strings.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;livy.server.spark.total.capacity&quot;:&quot;50&quot;}</p>
         */
        public Builder livyConfig(java.util.Map<String, String> livyConfig) {
            this.putBodyParameter("livyConfig", livyConfig);
            this.livyConfig = livyConfig;
            return this;
        }

        /**
         * <p>The name of the Livy server to reuse. If omitted, the service matches a server from the pool and creates one if necessary.</p>
         * 
         * <strong>example:</strong>
         * <p>livy-demo</p>
         */
        public Builder livyName(String livyName) {
            this.putBodyParameter("livyName", livyName);
            this.livyName = livyName;
            return this;
        }

        /**
         * <p>The name of the MaxCompute project where the Spark session is created.</p>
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
         * <p>The name of the MaxCompute compute quota used by the session. If a Livy server is specified, the quota must match the quota of the Livy server.</p>
         * 
         * <strong>example:</strong>
         * <p>spark_demo_quota</p>
         */
        public Builder quotaNickName(String quotaNickName) {
            this.putBodyParameter("quotaNickName", quotaNickName);
            this.quotaNickName = quotaNickName;
            return this;
        }

        /**
         * <p>The Spark session configuration, passed as a Base64-encoded string of a JSON object. The example configures two executors.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJzcGFyay5leGVjdXRvci5pbnN0YW5jZXMiOiIyIn0=</p>
         */
        public Builder sparkConfig(String sparkConfig) {
            this.putBodyParameter("sparkConfig", sparkConfig);
            this.sparkConfig = sparkConfig;
            return this;
        }

        @Override
        public CreateSparkSessionRequest build() {
            return new CreateSparkSessionRequest(this);
        } 

    } 

}
