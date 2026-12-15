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
 * {@link ListJobInstancesRequest} extends {@link RequestModel}
 *
 * <p>ListJobInstancesRequest</p>
 */
public class ListJobInstancesRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("jobName")
    private String jobName;

    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("project")
    private String project;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("callerOwner")
    private String callerOwner;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("end")
    private Long end;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("offset")
    private Integer offset;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("size")
    private Integer size;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("start")
    private Long start;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("state")
    private String state;

    private ListJobInstancesRequest(Builder builder) {
        super(builder);
        this.jobName = builder.jobName;
        this.project = builder.project;
        this.callerOwner = builder.callerOwner;
        this.end = builder.end;
        this.offset = builder.offset;
        this.size = builder.size;
        this.start = builder.start;
        this.state = builder.state;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListJobInstancesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return jobName
     */
    public String getJobName() {
        return this.jobName;
    }

    /**
     * @return project
     */
    public String getProject() {
        return this.project;
    }

    /**
     * @return callerOwner
     */
    public String getCallerOwner() {
        return this.callerOwner;
    }

    /**
     * @return end
     */
    public Long getEnd() {
        return this.end;
    }

    /**
     * @return offset
     */
    public Integer getOffset() {
        return this.offset;
    }

    /**
     * @return size
     */
    public Integer getSize() {
        return this.size;
    }

    /**
     * @return start
     */
    public Long getStart() {
        return this.start;
    }

    /**
     * @return state
     */
    public String getState() {
        return this.state;
    }

    public static final class Builder extends Request.Builder<ListJobInstancesRequest, Builder> {
        private String jobName; 
        private String project; 
        private String callerOwner; 
        private Long end; 
        private Integer offset; 
        private Integer size; 
        private Long start; 
        private String state; 

        private Builder() {
            super();
        } 

        private Builder(ListJobInstancesRequest request) {
            super(request);
            this.jobName = request.jobName;
            this.project = request.project;
            this.callerOwner = request.callerOwner;
            this.end = request.end;
            this.offset = request.offset;
            this.size = request.size;
            this.start = request.start;
            this.state = request.state;
        } 

        /**
         * <p>The job name.</p>
         * 
         * <strong>example:</strong>
         * <p>alink_expr_0_1946435_735466</p>
         */
        public Builder jobName(String jobName) {
            this.putPathParameter("jobName", jobName);
            this.jobName = jobName;
            return this;
        }

        /**
         * <p>The project name.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder project(String project) {
            this.putHostParameter("project", project);
            this.project = project;
            return this;
        }

        /**
         * <p>The owner of the job.</p>
         * 
         * <strong>example:</strong>
         * <p>12312</p>
         */
        public Builder callerOwner(String callerOwner) {
            this.putQueryParameter("callerOwner", callerOwner);
            this.callerOwner = callerOwner;
            return this;
        }

        /**
         * <p>The end time.</p>
         * 
         * <strong>example:</strong>
         * <p>1784237598</p>
         */
        public Builder end(Long end) {
            this.putQueryParameter("end", end);
            this.end = end;
            return this;
        }

        /**
         * <p>The start row of the query.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder offset(Integer offset) {
            this.putQueryParameter("offset", offset);
            this.offset = offset;
            return this;
        }

        /**
         * <p>The number of rows per page for a paged query.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder size(Integer size) {
            this.putQueryParameter("size", size);
            this.size = size;
            return this;
        }

        /**
         * <p>The start time.</p>
         * 
         * <strong>example:</strong>
         * <p>1784151198</p>
         */
        public Builder start(Long start) {
            this.putQueryParameter("start", start);
            this.start = start;
            return this;
        }

        /**
         * <p>The current execution status.</p>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        public Builder state(String state) {
            this.putQueryParameter("state", state);
            this.state = state;
            return this;
        }

        @Override
        public ListJobInstancesRequest build() {
            return new ListJobInstancesRequest(this);
        } 

    } 

}
