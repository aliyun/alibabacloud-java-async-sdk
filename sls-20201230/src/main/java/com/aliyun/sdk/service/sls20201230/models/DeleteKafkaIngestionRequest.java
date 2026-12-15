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
 * {@link DeleteKafkaIngestionRequest} extends {@link RequestModel}
 *
 * <p>DeleteKafkaIngestionRequest</p>
 */
public class DeleteKafkaIngestionRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("kafkaIngestionName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String kafkaIngestionName;

    private DeleteKafkaIngestionRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.kafkaIngestionName = builder.kafkaIngestionName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteKafkaIngestionRequest create() {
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
     * @return kafkaIngestionName
     */
    public String getKafkaIngestionName() {
        return this.kafkaIngestionName;
    }

    public static final class Builder extends Request.Builder<DeleteKafkaIngestionRequest, Builder> {
        private String project; 
        private String kafkaIngestionName; 

        private Builder() {
            super();
        } 

        private Builder(DeleteKafkaIngestionRequest request) {
            super(request);
            this.project = request.project;
            this.kafkaIngestionName = request.kafkaIngestionName;
        } 

        /**
         * <p>The name of the project.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ali-test-project</p>
         */
        public Builder project(String project) {
            this.putHostParameter("project", project);
            this.project = project;
            return this;
        }

        /**
         * <p>The name of the Kafka import task.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ingest-kafka-123456</p>
         */
        public Builder kafkaIngestionName(String kafkaIngestionName) {
            this.putPathParameter("kafkaIngestionName", kafkaIngestionName);
            this.kafkaIngestionName = kafkaIngestionName;
            return this;
        }

        @Override
        public DeleteKafkaIngestionRequest build() {
            return new DeleteKafkaIngestionRequest(this);
        } 

    } 

}
