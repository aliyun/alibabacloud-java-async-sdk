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
 * {@link CreateSourceModelRequest} extends {@link RequestModel}
 *
 * <p>CreateSourceModelRequest</p>
 */
public class CreateSourceModelRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("language")
    private String language;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("logstores")
    private java.util.List<String> logstores;

    private CreateSourceModelRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.language = builder.language;
        this.logstores = builder.logstores;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateSourceModelRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return project
     */
    public String getProject() {
        return this.project;
    }

    /**
     * @return language
     */
    public String getLanguage() {
        return this.language;
    }

    /**
     * @return logstores
     */
    public java.util.List<String> getLogstores() {
        return this.logstores;
    }

    public static final class Builder extends Request.Builder<CreateSourceModelRequest, Builder> {
        private String project; 
        private String language; 
        private java.util.List<String> logstores; 

        private Builder() {
            super();
        } 

        private Builder(CreateSourceModelRequest request) {
            super(request);
            this.project = request.project;
            this.language = request.language;
            this.logstores = request.logstores;
        } 

        /**
         * <p>The name of the project. The model belongs to the project, and each project corresponds to one model.</p>
         * 
         * <strong>example:</strong>
         * <p>my-project</p>
         */
        public Builder project(String project) {
            this.putHostParameter("project", project);
            this.project = project;
            return this;
        }

        /**
         * <p>The language used to generate the model. Valid values: zh_cn (Simplified Chinese) and en_us (English). Default value: zh_cn. This setting is not saved. If you do not specify this parameter when regenerating the model, the value falls back to zh_cn.</p>
         * 
         * <strong>example:</strong>
         * <p>zh_cn</p>
         */
        public Builder language(String language) {
            this.putBodyParameter("language", language);
            this.language = language;
            return this;
        }

        /**
         * <p>The list of Logstore names involved in the modeling task. If you omit this parameter or pass an empty array, all Logstores in the project are used for modeling.</p>
         */
        public Builder logstores(java.util.List<String> logstores) {
            this.putBodyParameter("logstores", logstores);
            this.logstores = logstores;
            return this;
        }

        @Override
        public CreateSourceModelRequest build() {
            return new CreateSourceModelRequest(this);
        } 

    } 

}
