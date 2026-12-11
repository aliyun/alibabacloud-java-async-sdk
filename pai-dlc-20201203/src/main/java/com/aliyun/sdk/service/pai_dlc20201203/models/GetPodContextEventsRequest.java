// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.pai_dlc20201203.models;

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
 * {@link GetPodContextEventsRequest} extends {@link RequestModel}
 *
 * <p>GetPodContextEventsRequest</p>
 */
public class GetPodContextEventsRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("JobId")
    private String jobId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("PodId")
    private String podId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BackLines")
    private Integer backLines;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ForwardLines")
    private Integer forwardLines;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Id")
    private String id;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Token")
    private String token;

    private GetPodContextEventsRequest(Builder builder) {
        super(builder);
        this.jobId = builder.jobId;
        this.podId = builder.podId;
        this.backLines = builder.backLines;
        this.forwardLines = builder.forwardLines;
        this.id = builder.id;
        this.token = builder.token;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetPodContextEventsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return jobId
     */
    public String getJobId() {
        return this.jobId;
    }

    /**
     * @return podId
     */
    public String getPodId() {
        return this.podId;
    }

    /**
     * @return backLines
     */
    public Integer getBackLines() {
        return this.backLines;
    }

    /**
     * @return forwardLines
     */
    public Integer getForwardLines() {
        return this.forwardLines;
    }

    /**
     * @return id
     */
    public String getId() {
        return this.id;
    }

    /**
     * @return token
     */
    public String getToken() {
        return this.token;
    }

    public static final class Builder extends Request.Builder<GetPodContextEventsRequest, Builder> {
        private String jobId; 
        private String podId; 
        private Integer backLines; 
        private Integer forwardLines; 
        private String id; 
        private String token; 

        private Builder() {
            super();
        } 

        private Builder(GetPodContextEventsRequest request) {
            super(request);
            this.jobId = request.jobId;
            this.podId = request.podId;
            this.backLines = request.backLines;
            this.forwardLines = request.forwardLines;
            this.id = request.id;
            this.token = request.token;
        } 

        /**
         * <p>The job ID.</p>
         * 
         * <strong>example:</strong>
         * <p>dlcxxxxxx</p>
         */
        public Builder jobId(String jobId) {
            this.putPathParameter("JobId", jobId);
            this.jobId = jobId;
            return this;
        }

        /**
         * <p>The ID of the task node to which the queried event belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>dlcxxxxxx-master-0</p>
         */
        public Builder podId(String podId) {
            this.putPathParameter("PodId", podId);
            this.podId = podId;
            return this;
        }

        /**
         * <p>The number of context events to retrieve before the event.</p>
         * 
         * <strong>example:</strong>
         * <p>25</p>
         */
        public Builder backLines(Integer backLines) {
            this.putQueryParameter("BackLines", backLines);
            this.backLines = backLines;
            return this;
        }

        /**
         * <p>The number of context events to retrieve after the event.</p>
         * 
         * <strong>example:</strong>
         * <p>25</p>
         */
        public Builder forwardLines(Integer forwardLines) {
            this.putQueryParameter("ForwardLines", forwardLines);
            this.forwardLines = forwardLines;
            return this;
        }

        /**
         * <p>The ID of the event, which is used to retrieve the related context.</p>
         * 
         * <strong>example:</strong>
         * <p>event-example-001</p>
         */
        public Builder id(String id) {
            this.putQueryParameter("Id", id);
            this.id = id;
            return this;
        }

        /**
         * <p>The temporary token used for authentication.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9*****</p>
         */
        public Builder token(String token) {
            this.putQueryParameter("Token", token);
            this.token = token;
            return this;
        }

        @Override
        public GetPodContextEventsRequest build() {
            return new GetPodContextEventsRequest(this);
        } 

    } 

}
