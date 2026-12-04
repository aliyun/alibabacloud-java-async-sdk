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
 * {@link ListLivyServerRequest} extends {@link RequestModel}
 *
 * <p>ListLivyServerRequest</p>
 */
public class ListLivyServerRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("imageType")
    private String imageType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("livyConfig")
    private String livyConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("projectName")
    private String projectName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("quotaNickName")
    private String quotaNickName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    private ListLivyServerRequest(Builder builder) {
        super(builder);
        this.imageType = builder.imageType;
        this.livyConfig = builder.livyConfig;
        this.projectName = builder.projectName;
        this.quotaNickName = builder.quotaNickName;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListLivyServerRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return imageType
     */
    public String getImageType() {
        return this.imageType;
    }

    /**
     * @return livyConfig
     */
    public String getLivyConfig() {
        return this.livyConfig;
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
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    public static final class Builder extends Request.Builder<ListLivyServerRequest, Builder> {
        private String imageType; 
        private String livyConfig; 
        private String projectName; 
        private String quotaNickName; 
        private String status; 

        private Builder() {
            super();
        } 

        private Builder(ListLivyServerRequest request) {
            super(request);
            this.imageType = request.imageType;
            this.livyConfig = request.livyConfig;
            this.projectName = request.projectName;
            this.quotaNickName = request.quotaNickName;
            this.status = request.status;
        } 

        /**
         * <p>The image type used to filter Livy servers. Valid values: 7u and 8u.</p>
         * 
         * <strong>example:</strong>
         * <p>8u</p>
         */
        public Builder imageType(String imageType) {
            this.putQueryParameter("imageType", imageType);
            this.imageType = imageType;
            return this;
        }

        /**
         * <p>The configuration used to filter Livy servers. Pass a JSON object string where both keys and values are strings. The system performs an exact match based on the complete configuration. The order of keys does not affect the result.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;livy.server.spark.total.capacity&quot;:&quot;50&quot;}</p>
         */
        public Builder livyConfig(String livyConfig) {
            this.putQueryParameter("livyConfig", livyConfig);
            this.livyConfig = livyConfig;
            return this;
        }

        /**
         * <p>The name of the MaxCompute project used to filter Livy servers. The system performs an exact match based on the project name.</p>
         * 
         * <strong>example:</strong>
         * <p>spark_demo_project</p>
         */
        public Builder projectName(String projectName) {
            this.putQueryParameter("projectName", projectName);
            this.projectName = projectName;
            return this;
        }

        /**
         * <p>The name of the MaxCompute compute quota used to filter Livy servers. The system performs an exact match based on the quota name.</p>
         * 
         * <strong>example:</strong>
         * <p>spark_demo_quota</p>
         */
        public Builder quotaNickName(String quotaNickName) {
            this.putQueryParameter("quotaNickName", quotaNickName);
            this.quotaNickName = quotaNickName;
            return this;
        }

        /**
         * <p>The status used to filter Livy servers. Valid values: Waiting, Starting, Running, Restarting, Terminating, Terminated, and Failed. If you do not specify this parameter, the results are not filtered by status.</p>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        public Builder status(String status) {
            this.putQueryParameter("status", status);
            this.status = status;
            return this;
        }

        @Override
        public ListLivyServerRequest build() {
            return new ListLivyServerRequest(this);
        } 

    } 

}
