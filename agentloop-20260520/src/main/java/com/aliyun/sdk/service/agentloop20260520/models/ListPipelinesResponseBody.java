// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentloop20260520.models;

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
 * {@link ListPipelinesResponseBody} extends {@link TeaModel}
 *
 * <p>ListPipelinesResponseBody</p>
 */
public class ListPipelinesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("pipelines")
    private java.util.List<Pipelines> pipelines;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("totalCount")
    private Integer totalCount;

    private ListPipelinesResponseBody(Builder builder) {
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.pipelines = builder.pipelines;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListPipelinesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return pipelines
     */
    public java.util.List<Pipelines> getPipelines() {
        return this.pipelines;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private Integer maxResults; 
        private String nextToken; 
        private java.util.List<Pipelines> pipelines; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(ListPipelinesResponseBody model) {
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.pipelines = model.pipelines;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The maximum number of entries per page passed in the request. This value is echoed back.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The token for the next page. An empty string indicates that the last page is reached.</p>
         * 
         * <strong>example:</strong>
         * <p>MTIzNDU2Nzg5MA==</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The list of pipelines.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;pipelineName&quot;:&quot;my-pipeline&quot;,&quot;regionId&quot;:&quot;cn-hangzhou&quot;,&quot;scheduleType&quot;:&quot;RunOnce&quot;,&quot;scheduleStatus&quot;:&quot;None&quot;}]</p>
         */
        public Builder pipelines(java.util.List<Pipelines> pipelines) {
            this.pipelines = pipelines;
            return this;
        }

        /**
         * <p>The request ID, which is used to locate the request when troubleshooting issues.</p>
         * 
         * <strong>example:</strong>
         * <p>9ACFB10A-1B2C-3D4E-5F6G-7H8I9J0K1L2M</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of pipelines that meet the filter conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListPipelinesResponseBody build() {
            return new ListPipelinesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListPipelinesResponseBody} extends {@link TeaModel}
     *
     * <p>ListPipelinesResponseBody</p>
     */
    public static class Continuous extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("fromTime")
        private Long fromTime;

        private Continuous(Builder builder) {
            this.fromTime = builder.fromTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Continuous create() {
            return builder().build();
        }

        /**
         * @return fromTime
         */
        public Long getFromTime() {
            return this.fromTime;
        }

        public static final class Builder {
            private Long fromTime; 

            private Builder() {
            } 

            private Builder(Continuous model) {
                this.fromTime = model.fromTime;
            } 

            /**
             * <p>The bootstrap start time. The value is a UNIX timestamp in seconds, which has the same precision as runOnce/scheduled.fromTime. Millisecond values greater than or equal to 1e12 are automatically converted. The cursor starts from this time aligned to the grid and catches up window by window. After catching up, it switches to minute intervals. By default, it starts from the current time and processes only incremental data.</p>
             * 
             * <strong>example:</strong>
             * <p>1735660800</p>
             */
            public Builder fromTime(Long fromTime) {
                this.fromTime = fromTime;
                return this;
            }

            public Continuous build() {
                return new Continuous(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListPipelinesResponseBody} extends {@link TeaModel}
     *
     * <p>ListPipelinesResponseBody</p>
     */
    public static class RunOnce extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("fromTime")
        private Long fromTime;

        @com.aliyun.core.annotation.NameInMap("toTime")
        private Long toTime;

        private RunOnce(Builder builder) {
            this.fromTime = builder.fromTime;
            this.toTime = builder.toTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RunOnce create() {
            return builder().build();
        }

        /**
         * @return fromTime
         */
        public Long getFromTime() {
            return this.fromTime;
        }

        /**
         * @return toTime
         */
        public Long getToTime() {
            return this.toTime;
        }

        public static final class Builder {
            private Long fromTime; 
            private Long toTime; 

            private Builder() {
            } 

            private Builder(RunOnce model) {
                this.fromTime = model.fromTime;
                this.toTime = model.toTime;
            } 

            /**
             * <p>The start time of the time slice. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1735660800000</p>
             */
            public Builder fromTime(Long fromTime) {
                this.fromTime = fromTime;
                return this;
            }

            /**
             * <p>The end time of the time slice. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1735747200000</p>
             */
            public Builder toTime(Long toTime) {
                this.toTime = toTime;
                return this;
            }

            public RunOnce build() {
                return new RunOnce(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListPipelinesResponseBody} extends {@link TeaModel}
     *
     * <p>ListPipelinesResponseBody</p>
     */
    public static class Scheduled extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("dataWindow")
        private String dataWindow;

        @com.aliyun.core.annotation.NameInMap("fromTime")
        private Long fromTime;

        @com.aliyun.core.annotation.NameInMap("interval")
        private String interval;

        private Scheduled(Builder builder) {
            this.dataWindow = builder.dataWindow;
            this.fromTime = builder.fromTime;
            this.interval = builder.interval;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Scheduled create() {
            return builder().build();
        }

        /**
         * @return dataWindow
         */
        public String getDataWindow() {
            return this.dataWindow;
        }

        /**
         * @return fromTime
         */
        public Long getFromTime() {
            return this.fromTime;
        }

        /**
         * @return interval
         */
        public String getInterval() {
            return this.interval;
        }

        public static final class Builder {
            private String dataWindow; 
            private Long fromTime; 
            private String interval; 

            private Builder() {
            } 

            private Builder(Scheduled model) {
                this.dataWindow = model.dataWindow;
                this.fromTime = model.fromTime;
                this.interval = model.interval;
            } 

            /**
             * <p>The data timestamp range each time you execute. The format is [start,end), which includes the start time but excludes the end time. The calculation is based on the scheduled time to execute from left to right. ±integer s/m/h/d indicates an offset, @s/m/h/d indicates rounding down, and 0s indicates the base time. The time is calculated in the UTC+8 time zone. For example, [-1d@d+12h,-1d@d+18h) indicates 12:00 to 18:00 on the previous day. This parameter applies only to Logstore time query epoch nodes. It cannot be enabled at the same time as border extension, and the end time cannot be later than the time to execute.</p>
             * 
             * <strong>example:</strong>
             * <p>[-1d@d+12h,-1d@d+18h)</p>
             */
            public Builder dataWindow(String dataWindow) {
                this.dataWindow = dataWindow;
                return this;
            }

            /**
             * <p>The start time of the scheduling. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1735660800000</p>
             */
            public Builder fromTime(Long fromTime) {
                this.fromTime = fromTime;
                return this;
            }

            /**
             * <p>The scheduling interval, such as 1h or 30m.</p>
             * 
             * <strong>example:</strong>
             * <p>1h</p>
             */
            public Builder interval(String interval) {
                this.interval = interval;
                return this;
            }

            public Scheduled build() {
                return new Scheduled(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListPipelinesResponseBody} extends {@link TeaModel}
     *
     * <p>ListPipelinesResponseBody</p>
     */
    public static class ExecutePolicy extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("continuous")
        private Continuous continuous;

        @com.aliyun.core.annotation.NameInMap("mode")
        private String mode;

        @com.aliyun.core.annotation.NameInMap("runOnce")
        private RunOnce runOnce;

        @com.aliyun.core.annotation.NameInMap("scheduled")
        private Scheduled scheduled;

        private ExecutePolicy(Builder builder) {
            this.continuous = builder.continuous;
            this.mode = builder.mode;
            this.runOnce = builder.runOnce;
            this.scheduled = builder.scheduled;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ExecutePolicy create() {
            return builder().build();
        }

        /**
         * @return continuous
         */
        public Continuous getContinuous() {
            return this.continuous;
        }

        /**
         * @return mode
         */
        public String getMode() {
            return this.mode;
        }

        /**
         * @return runOnce
         */
        public RunOnce getRunOnce() {
            return this.runOnce;
        }

        /**
         * @return scheduled
         */
        public Scheduled getScheduled() {
            return this.scheduled;
        }

        public static final class Builder {
            private Continuous continuous; 
            private String mode; 
            private RunOnce runOnce; 
            private Scheduled scheduled; 

            private Builder() {
            } 

            private Builder(ExecutePolicy model) {
                this.continuous = model.continuous;
                this.mode = model.mode;
                this.runOnce = model.runOnce;
                this.scheduled = model.scheduled;
            } 

            /**
             * <p>The continuous execution configuration. This configuration is used when type is set to trace. The processing frequency is a fixed value managed by the server.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;fromTime&quot;:1735660800}</p>
             */
            public Builder continuous(Continuous continuous) {
                this.continuous = continuous;
                return this;
            }

            /**
             * <p>The scheduling mode. RunOnce indicates one-time execution, and Scheduled indicates periodic scheduling.</p>
             * 
             * <strong>example:</strong>
             * <p>RunOnce</p>
             */
            public Builder mode(String mode) {
                this.mode = mode;
                return this;
            }

            /**
             * <p>The parameters for one-time execution. This parameter has a value only when mode is set to RunOnce.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;fromTime&quot;:1735660800000,&quot;toTime&quot;:1735747200000}</p>
             */
            public Builder runOnce(RunOnce runOnce) {
                this.runOnce = runOnce;
                return this;
            }

            /**
             * <p>The parameters for periodic scheduling. This parameter has a value only when mode is set to Scheduled.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;fromTime&quot;:1735660800000,&quot;interval&quot;:&quot;1h&quot;}</p>
             */
            public Builder scheduled(Scheduled scheduled) {
                this.scheduled = scheduled;
                return this;
            }

            public ExecutePolicy build() {
                return new ExecutePolicy(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListPipelinesResponseBody} extends {@link TeaModel}
     *
     * <p>ListPipelinesResponseBody</p>
     */
    public static class Nodes extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("parameters")
        private java.util.Map<String, ?> parameters;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private Nodes(Builder builder) {
            this.id = builder.id;
            this.parameters = builder.parameters;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Nodes create() {
            return builder().build();
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return parameters
         */
        public java.util.Map<String, ?> getParameters() {
            return this.parameters;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String id; 
            private java.util.Map<String, ?> parameters; 
            private String type; 

            private Builder() {
            } 

            private Builder(Nodes model) {
                this.id = model.id;
                this.parameters = model.parameters;
                this.type = model.type;
            } 

            /**
             * <p>The node ID.</p>
             * 
             * <strong>example:</strong>
             * <p>stage_1</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The node parameters. The parameters use a key-value structure and vary based on the node type.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;stageId&quot;:&quot;stage_1&quot;}</p>
             */
            public Builder parameters(java.util.Map<String, ?> parameters) {
                this.parameters = parameters;
                return this;
            }

            /**
             * <p>The node type.</p>
             * 
             * <strong>example:</strong>
             * <p>annotation-stage</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Nodes build() {
                return new Nodes(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListPipelinesResponseBody} extends {@link TeaModel}
     *
     * <p>ListPipelinesResponseBody</p>
     */
    public static class Pipeline extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("nodes")
        private java.util.List<Nodes> nodes;

        private Pipeline(Builder builder) {
            this.nodes = builder.nodes;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Pipeline create() {
            return builder().build();
        }

        /**
         * @return nodes
         */
        public java.util.List<Nodes> getNodes() {
            return this.nodes;
        }

        public static final class Builder {
            private java.util.List<Nodes> nodes; 

            private Builder() {
            } 

            private Builder(Pipeline model) {
                this.nodes = model.nodes;
            } 

            /**
             * <p>The list of orchestration nodes.</p>
             */
            public Builder nodes(java.util.List<Nodes> nodes) {
                this.nodes = nodes;
                return this;
            }

            public Pipeline build() {
                return new Pipeline(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListPipelinesResponseBody} extends {@link TeaModel}
     *
     * <p>ListPipelinesResponseBody</p>
     */
    public static class Dataset extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("agentSpace")
        private String agentSpace;

        @com.aliyun.core.annotation.NameInMap("dataset")
        private String dataset;

        private Dataset(Builder builder) {
            this.agentSpace = builder.agentSpace;
            this.dataset = builder.dataset;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Dataset create() {
            return builder().build();
        }

        /**
         * @return agentSpace
         */
        public String getAgentSpace() {
            return this.agentSpace;
        }

        /**
         * @return dataset
         */
        public String getDataset() {
            return this.dataset;
        }

        public static final class Builder {
            private String agentSpace; 
            private String dataset; 

            private Builder() {
            } 

            private Builder(Dataset model) {
                this.agentSpace = model.agentSpace;
                this.dataset = model.dataset;
            } 

            /**
             * <p>The name of the AgentSpace to which the default destination dataset belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>my-agent-space</p>
             */
            public Builder agentSpace(String agentSpace) {
                this.agentSpace = agentSpace;
                return this;
            }

            /**
             * <p>The name of the default destination dataset.</p>
             * 
             * <strong>example:</strong>
             * <p>other-result</p>
             */
            public Builder dataset(String dataset) {
                this.dataset = dataset;
                return this;
            }

            public Dataset build() {
                return new Dataset(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListPipelinesResponseBody} extends {@link TeaModel}
     *
     * <p>ListPipelinesResponseBody</p>
     */
    public static class DefaultSink extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("dataset")
        private Dataset dataset;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private DefaultSink(Builder builder) {
            this.dataset = builder.dataset;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DefaultSink create() {
            return builder().build();
        }

        /**
         * @return dataset
         */
        public Dataset getDataset() {
            return this.dataset;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private Dataset dataset; 
            private String type; 

            private Builder() {
            } 

            private Builder(DefaultSink model) {
                this.dataset = model.dataset;
                this.type = model.type;
            } 

            /**
             * <p>The default destination dataset.</p>
             */
            public Builder dataset(Dataset dataset) {
                this.dataset = dataset;
                return this;
            }

            /**
             * <p>The default sink type. Currently, only dataset is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>dataset</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public DefaultSink build() {
                return new DefaultSink(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListPipelinesResponseBody} extends {@link TeaModel}
     *
     * <p>ListPipelinesResponseBody</p>
     */
    public static class SinkDataset extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("agentSpace")
        private String agentSpace;

        @com.aliyun.core.annotation.NameInMap("dataset")
        private String dataset;

        private SinkDataset(Builder builder) {
            this.agentSpace = builder.agentSpace;
            this.dataset = builder.dataset;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SinkDataset create() {
            return builder().build();
        }

        /**
         * @return agentSpace
         */
        public String getAgentSpace() {
            return this.agentSpace;
        }

        /**
         * @return dataset
         */
        public String getDataset() {
            return this.dataset;
        }

        public static final class Builder {
            private String agentSpace; 
            private String dataset; 

            private Builder() {
            } 

            private Builder(SinkDataset model) {
                this.agentSpace = model.agentSpace;
                this.dataset = model.dataset;
            } 

            /**
             * <p>The name of the AgentSpace to which the destination dataset belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>my-agent-space</p>
             */
            public Builder agentSpace(String agentSpace) {
                this.agentSpace = agentSpace;
                return this;
            }

            /**
             * <p>The name of the destination dataset.</p>
             * 
             * <strong>example:</strong>
             * <p>refund-result</p>
             */
            public Builder dataset(String dataset) {
                this.dataset = dataset;
                return this;
            }

            public SinkDataset build() {
                return new SinkDataset(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListPipelinesResponseBody} extends {@link TeaModel}
     *
     * <p>ListPipelinesResponseBody</p>
     */
    public static class Sink extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("dataset")
        private SinkDataset dataset;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private Sink(Builder builder) {
            this.dataset = builder.dataset;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Sink create() {
            return builder().build();
        }

        /**
         * @return dataset
         */
        public SinkDataset getDataset() {
            return this.dataset;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private SinkDataset dataset; 
            private String type; 

            private Builder() {
            } 

            private Builder(Sink model) {
                this.dataset = model.dataset;
                this.type = model.type;
            } 

            /**
             * <p>The destination dataset for the route.</p>
             */
            public Builder dataset(SinkDataset dataset) {
                this.dataset = dataset;
                return this;
            }

            /**
             * <p>The sink type for the route. Currently, only dataset is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>dataset</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Sink build() {
                return new Sink(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListPipelinesResponseBody} extends {@link TeaModel}
     *
     * <p>ListPipelinesResponseBody</p>
     */
    public static class Routes extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("expression")
        private String expression;

        @com.aliyun.core.annotation.NameInMap("id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("sink")
        private Sink sink;

        private Routes(Builder builder) {
            this.expression = builder.expression;
            this.id = builder.id;
            this.sink = builder.sink;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Routes create() {
            return builder().build();
        }

        /**
         * @return expression
         */
        public String getExpression() {
            return this.expression;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return sink
         */
        public Sink getSink() {
            return this.sink;
        }

        public static final class Builder {
            private String expression; 
            private String id; 
            private Sink sink; 

            private Builder() {
            } 

            private Builder(Routes model) {
                this.expression = model.expression;
                this.id = model.id;
                this.sink = model.sink;
            } 

            /**
             * <p>The route expression in Search Processing Language (SPL). Only where, project, and extend are supported.</p>
             * 
             * <strong>example:</strong>
             * <ul>
             * <li>| where intent = &quot;refund&quot;</li>
             * </ul>
             */
            public Builder expression(String expression) {
                this.expression = expression;
                return this;
            }

            /**
             * <p>The route ID.</p>
             * 
             * <strong>example:</strong>
             * <p>refund</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The sink for the route.</p>
             */
            public Builder sink(Sink sink) {
                this.sink = sink;
                return this;
            }

            public Routes build() {
                return new Routes(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListPipelinesResponseBody} extends {@link TeaModel}
     *
     * <p>ListPipelinesResponseBody</p>
     */
    public static class Condition extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("defaultSink")
        private DefaultSink defaultSink;

        @com.aliyun.core.annotation.NameInMap("matchMode")
        private String matchMode;

        @com.aliyun.core.annotation.NameInMap("routes")
        private java.util.List<Routes> routes;

        private Condition(Builder builder) {
            this.defaultSink = builder.defaultSink;
            this.matchMode = builder.matchMode;
            this.routes = builder.routes;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Condition create() {
            return builder().build();
        }

        /**
         * @return defaultSink
         */
        public DefaultSink getDefaultSink() {
            return this.defaultSink;
        }

        /**
         * @return matchMode
         */
        public String getMatchMode() {
            return this.matchMode;
        }

        /**
         * @return routes
         */
        public java.util.List<Routes> getRoutes() {
            return this.routes;
        }

        public static final class Builder {
            private DefaultSink defaultSink; 
            private String matchMode; 
            private java.util.List<Routes> routes; 

            private Builder() {
            } 

            private Builder(Condition model) {
                this.defaultSink = model.defaultSink;
                this.matchMode = model.matchMode;
                this.routes = model.routes;
            } 

            /**
             * <p>The default sink used when no conditional route is matched.</p>
             */
            public Builder defaultSink(DefaultSink defaultSink) {
                this.defaultSink = defaultSink;
                return this;
            }

            /**
             * <p>The route matching mode. Currently, only all is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>all</p>
             */
            public Builder matchMode(String matchMode) {
                this.matchMode = matchMode;
                return this;
            }

            /**
             * <p>The list of conditional routes.</p>
             */
            public Builder routes(java.util.List<Routes> routes) {
                this.routes = routes;
                return this;
            }

            public Condition build() {
                return new Condition(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListPipelinesResponseBody} extends {@link TeaModel}
     *
     * <p>ListPipelinesResponseBody</p>
     */
    public static class PipelinesSinkDataset extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("agentSpace")
        private String agentSpace;

        @com.aliyun.core.annotation.NameInMap("dataset")
        private String dataset;

        private PipelinesSinkDataset(Builder builder) {
            this.agentSpace = builder.agentSpace;
            this.dataset = builder.dataset;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PipelinesSinkDataset create() {
            return builder().build();
        }

        /**
         * @return agentSpace
         */
        public String getAgentSpace() {
            return this.agentSpace;
        }

        /**
         * @return dataset
         */
        public String getDataset() {
            return this.dataset;
        }

        public static final class Builder {
            private String agentSpace; 
            private String dataset; 

            private Builder() {
            } 

            private Builder(PipelinesSinkDataset model) {
                this.agentSpace = model.agentSpace;
                this.dataset = model.dataset;
            } 

            /**
             * <p>The name of the AgentSpace to which the destination dataset belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>my-agent-space</p>
             */
            public Builder agentSpace(String agentSpace) {
                this.agentSpace = agentSpace;
                return this;
            }

            /**
             * <p>The name of the destination dataset.</p>
             * 
             * <strong>example:</strong>
             * <p>my-dataset</p>
             */
            public Builder dataset(String dataset) {
                this.dataset = dataset;
                return this;
            }

            public PipelinesSinkDataset build() {
                return new PipelinesSinkDataset(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListPipelinesResponseBody} extends {@link TeaModel}
     *
     * <p>ListPipelinesResponseBody</p>
     */
    public static class PipelinesSink extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("condition")
        private Condition condition;

        @com.aliyun.core.annotation.NameInMap("dataset")
        private PipelinesSinkDataset dataset;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private PipelinesSink(Builder builder) {
            this.condition = builder.condition;
            this.dataset = builder.dataset;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PipelinesSink create() {
            return builder().build();
        }

        /**
         * @return condition
         */
        public Condition getCondition() {
            return this.condition;
        }

        /**
         * @return dataset
         */
        public PipelinesSinkDataset getDataset() {
            return this.dataset;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private Condition condition; 
            private PipelinesSinkDataset dataset; 
            private String type; 

            private Builder() {
            } 

            private Builder(PipelinesSink model) {
                this.condition = model.condition;
                this.dataset = model.dataset;
                this.type = model.type;
            } 

            /**
             * <p>The conditional routing configuration. This parameter is used only when the sink type is condition.</p>
             */
            public Builder condition(Condition condition) {
                this.condition = condition;
                return this;
            }

            /**
             * <p>The destination dataset configuration for the dataset sink. This parameter is used only when the sink type is dataset.</p>
             */
            public Builder dataset(PipelinesSinkDataset dataset) {
                this.dataset = dataset;
                return this;
            }

            /**
             * <p>The sink type. Valid values: dataset and condition.</p>
             * 
             * <strong>example:</strong>
             * <p>condition</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public PipelinesSink build() {
                return new PipelinesSink(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListPipelinesResponseBody} extends {@link TeaModel}
     *
     * <p>ListPipelinesResponseBody</p>
     */
    public static class SourceDataset extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("dataset")
        private String dataset;

        @com.aliyun.core.annotation.NameInMap("filter")
        private String filter;

        @com.aliyun.core.annotation.NameInMap("version")
        private String version;

        private SourceDataset(Builder builder) {
            this.dataset = builder.dataset;
            this.filter = builder.filter;
            this.version = builder.version;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SourceDataset create() {
            return builder().build();
        }

        /**
         * @return dataset
         */
        public String getDataset() {
            return this.dataset;
        }

        /**
         * @return filter
         */
        public String getFilter() {
            return this.filter;
        }

        /**
         * @return version
         */
        public String getVersion() {
            return this.version;
        }

        public static final class Builder {
            private String dataset; 
            private String filter; 
            private String version; 

            private Builder() {
            } 

            private Builder(SourceDataset model) {
                this.dataset = model.dataset;
                this.filter = model.filter;
                this.version = model.version;
            } 

            /**
             * <p>The name of the source dataset.</p>
             * 
             * <strong>example:</strong>
             * <p>my-dataset</p>
             */
            public Builder dataset(String dataset) {
                this.dataset = dataset;
                return this;
            }

            /**
             * <p>The data filtering conditions for the dataset.</p>
             * 
             * <strong>example:</strong>
             * <p>status = &quot;pending&quot;</p>
             */
            public Builder filter(String filter) {
                this.filter = filter;
                return this;
            }

            /**
             * <p>The version of the source dataset.</p>
             * 
             * <strong>example:</strong>
             * <p>v1</p>
             */
            public Builder version(String version) {
                this.version = version;
                return this;
            }

            public SourceDataset build() {
                return new SourceDataset(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListPipelinesResponseBody} extends {@link TeaModel}
     *
     * <p>ListPipelinesResponseBody</p>
     */
    public static class InputFields extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private InputFields(Builder builder) {
            this.name = builder.name;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InputFields create() {
            return builder().build();
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String name; 
            private String type; 

            private Builder() {
            } 

            private Builder(InputFields model) {
                this.name = model.name;
                this.type = model.type;
            } 

            /**
             * <p>The name of the field.</p>
             * 
             * <strong>example:</strong>
             * <p>question</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The type of the field. Valid values: text, long, double, and json.</p>
             * 
             * <strong>example:</strong>
             * <p>text</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public InputFields build() {
                return new InputFields(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListPipelinesResponseBody} extends {@link TeaModel}
     *
     * <p>ListPipelinesResponseBody</p>
     */
    public static class Logstore extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("logstore")
        private String logstore;

        @com.aliyun.core.annotation.NameInMap("project")
        private String project;

        @com.aliyun.core.annotation.NameInMap("query")
        private String query;

        private Logstore(Builder builder) {
            this.logstore = builder.logstore;
            this.project = builder.project;
            this.query = builder.query;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Logstore create() {
            return builder().build();
        }

        /**
         * @return logstore
         */
        public String getLogstore() {
            return this.logstore;
        }

        /**
         * @return project
         */
        public String getProject() {
            return this.project;
        }

        /**
         * @return query
         */
        public String getQuery() {
            return this.query;
        }

        public static final class Builder {
            private String logstore; 
            private String project; 
            private String query; 

            private Builder() {
            } 

            private Builder(Logstore model) {
                this.logstore = model.logstore;
                this.project = model.project;
                this.query = model.query;
            } 

            /**
             * <p>The name of the SLS Logstore.</p>
             * 
             * <strong>example:</strong>
             * <p>my-sls-logstore</p>
             */
            public Builder logstore(String logstore) {
                this.logstore = logstore;
                return this;
            }

            /**
             * <p>The name of the SLS project.</p>
             * 
             * <strong>example:</strong>
             * <p>my-sls-project</p>
             */
            public Builder project(String project) {
                this.project = project;
                return this;
            }

            /**
             * <p>The filtered query statement, which uses the SLS query and analysis syntax.</p>
             * 
             * <strong>example:</strong>
             * <ul>
             * <li>| SELECT *</li>
             * </ul>
             */
            public Builder query(String query) {
                this.query = query;
                return this;
            }

            public Logstore build() {
                return new Logstore(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListPipelinesResponseBody} extends {@link TeaModel}
     *
     * <p>ListPipelinesResponseBody</p>
     */
    public static class Enrich extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("columns")
        private java.util.List<String> columns;

        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        private Enrich(Builder builder) {
            this.columns = builder.columns;
            this.enabled = builder.enabled;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Enrich create() {
            return builder().build();
        }

        /**
         * @return columns
         */
        public java.util.List<String> getColumns() {
            return this.columns;
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        public static final class Builder {
            private java.util.List<String> columns; 
            private Boolean enabled; 

            private Builder() {
            } 

            private Builder(Enrich model) {
                this.columns = model.columns;
                this.enabled = model.enabled;
            } 

            /**
             * <p>The list of enrichment columns. This parameter is retained for compatibility. The current implementation outputs a single fixed column named agent_trajectory, and this parameter no longer affects the output.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;input&quot;,&quot;output&quot;,&quot;session_id&quot;]</p>
             */
            public Builder columns(java.util.List<String> columns) {
                this.columns = columns;
                return this;
            }

            /**
             * <p>Specifies whether to enable trajectory enrichment.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            public Enrich build() {
                return new Enrich(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListPipelinesResponseBody} extends {@link TeaModel}
     *
     * <p>ListPipelinesResponseBody</p>
     */
    public static class Trajectory extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("enrich")
        private Enrich enrich;

        private Trajectory(Builder builder) {
            this.enrich = builder.enrich;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Trajectory create() {
            return builder().build();
        }

        /**
         * @return enrich
         */
        public Enrich getEnrich() {
            return this.enrich;
        }

        public static final class Builder {
            private Enrich enrich; 

            private Builder() {
            } 

            private Builder(Trajectory model) {
                this.enrich = model.enrich;
            } 

            /**
             * <p>The trajectory enrichment configuration. It mounts trajectory data into the cleaning result by trace_id. When writing to the dataset, the data is stored in the fixed column agent_trajectory, and the column value is the trajectory JSON content.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;enabled&quot;:true,&quot;columns&quot;:[&quot;input&quot;,&quot;output&quot;]}</p>
             */
            public Builder enrich(Enrich enrich) {
                this.enrich = enrich;
                return this;
            }

            public Trajectory build() {
                return new Trajectory(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListPipelinesResponseBody} extends {@link TeaModel}
     *
     * <p>ListPipelinesResponseBody</p>
     */
    public static class Source extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("dataset")
        private SourceDataset dataset;

        @com.aliyun.core.annotation.NameInMap("inputFields")
        private java.util.List<InputFields> inputFields;

        @com.aliyun.core.annotation.NameInMap("logstore")
        private Logstore logstore;

        @com.aliyun.core.annotation.NameInMap("oss")
        private PipelineOssSource oss;

        @com.aliyun.core.annotation.NameInMap("trajectory")
        private Trajectory trajectory;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private Source(Builder builder) {
            this.dataset = builder.dataset;
            this.inputFields = builder.inputFields;
            this.logstore = builder.logstore;
            this.oss = builder.oss;
            this.trajectory = builder.trajectory;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Source create() {
            return builder().build();
        }

        /**
         * @return dataset
         */
        public SourceDataset getDataset() {
            return this.dataset;
        }

        /**
         * @return inputFields
         */
        public java.util.List<InputFields> getInputFields() {
            return this.inputFields;
        }

        /**
         * @return logstore
         */
        public Logstore getLogstore() {
            return this.logstore;
        }

        /**
         * @return oss
         */
        public PipelineOssSource getOss() {
            return this.oss;
        }

        /**
         * @return trajectory
         */
        public Trajectory getTrajectory() {
            return this.trajectory;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private SourceDataset dataset; 
            private java.util.List<InputFields> inputFields; 
            private Logstore logstore; 
            private PipelineOssSource oss; 
            private Trajectory trajectory; 
            private String type; 

            private Builder() {
            } 

            private Builder(Source model) {
                this.dataset = model.dataset;
                this.inputFields = model.inputFields;
                this.logstore = model.logstore;
                this.oss = model.oss;
                this.trajectory = model.trajectory;
                this.type = model.type;
            } 

            /**
             * <p>The Dataset datasource config under the current AgentSpace.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;dataset&quot;:&quot;my-dataset&quot;,&quot;filter&quot;:&quot;status = &quot;pending&quot;&quot;}</p>
             */
            public Builder dataset(SourceDataset dataset) {
                this.dataset = dataset;
                return this;
            }

            /**
             * <p>The input fields and their types. For OSS sources, the fields are derived from the file structure.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;name&quot;:&quot;question&quot;,&quot;type&quot;:&quot;text&quot;}]</p>
             */
            public Builder inputFields(java.util.List<InputFields> inputFields) {
                this.inputFields = inputFields;
                return this;
            }

            /**
             * <p>The SLS Logstore datasource config.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;project&quot;:&quot;my-sls-project&quot;,&quot;logstore&quot;:&quot;agent-logs&quot;}</p>
             */
            public Builder logstore(Logstore logstore) {
                this.logstore = logstore;
                return this;
            }

            /**
             * <p>When source.type is set to oss, source.oss echoes format, region, roleArn, and uri. The initial version does not have available formatOptions configuration keys, and empty configurations do not appear in the response.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;format&quot;:&quot;lerobot&quot;,&quot;region&quot;:&quot;cn-beijing&quot;,&quot;roleArn&quot;:&quot;acs:ram::1234567890123456:role/oss-reader&quot;,&quot;uri&quot;:&quot;oss://example-bucket/robot-datasets/example/&quot;}</p>
             */
            public Builder oss(PipelineOssSource oss) {
                this.oss = oss;
                return this;
            }

            /**
             * <p>The trajectory data configuration. This parameter is optional and takes effect only when the type is trace. It retrieves ATIF standard trajectory data from the trajectory cleaning service and extends the data by feature.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;enrich&quot;:{&quot;enabled&quot;:true,&quot;columns&quot;:[&quot;input&quot;,&quot;output&quot;]}}</p>
             */
            public Builder trajectory(Trajectory trajectory) {
                this.trajectory = trajectory;
                return this;
            }

            /**
             * <p>The type of the data source. Valid values: logstore, dataset, trace, and oss. The trace value indicates a trace signal-driven processing mode. The validity of the enumerated values is verified by the server.</p>
             * 
             * <strong>example:</strong>
             * <p>dataset</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Source build() {
                return new Source(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListPipelinesResponseBody} extends {@link TeaModel}
     *
     * <p>ListPipelinesResponseBody</p>
     */
    public static class Pipelines extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("committedWatermark")
        private Long committedWatermark;

        @com.aliyun.core.annotation.NameInMap("createTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("executePolicy")
        private ExecutePolicy executePolicy;

        @com.aliyun.core.annotation.NameInMap("lastRunId")
        private String lastRunId;

        @com.aliyun.core.annotation.NameInMap("lastRunStatus")
        private String lastRunStatus;

        @com.aliyun.core.annotation.NameInMap("nextTriggerTime")
        private Long nextTriggerTime;

        @com.aliyun.core.annotation.NameInMap("pausedReason")
        private String pausedReason;

        @com.aliyun.core.annotation.NameInMap("pipeline")
        private Pipeline pipeline;

        @com.aliyun.core.annotation.NameInMap("pipelineKind")
        private String pipelineKind;

        @com.aliyun.core.annotation.NameInMap("pipelineName")
        private String pipelineName;

        @com.aliyun.core.annotation.NameInMap("regionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("scheduleStatus")
        private String scheduleStatus;

        @com.aliyun.core.annotation.NameInMap("scheduleType")
        private String scheduleType;

        @com.aliyun.core.annotation.NameInMap("sink")
        private PipelinesSink sink;

        @com.aliyun.core.annotation.NameInMap("source")
        private Source source;

        @com.aliyun.core.annotation.NameInMap("updateTime")
        private String updateTime;

        @com.aliyun.core.annotation.NameInMap("version")
        private Integer version;

        @com.aliyun.core.annotation.NameInMap("workspace")
        private String workspace;

        private Pipelines(Builder builder) {
            this.committedWatermark = builder.committedWatermark;
            this.createTime = builder.createTime;
            this.description = builder.description;
            this.executePolicy = builder.executePolicy;
            this.lastRunId = builder.lastRunId;
            this.lastRunStatus = builder.lastRunStatus;
            this.nextTriggerTime = builder.nextTriggerTime;
            this.pausedReason = builder.pausedReason;
            this.pipeline = builder.pipeline;
            this.pipelineKind = builder.pipelineKind;
            this.pipelineName = builder.pipelineName;
            this.regionId = builder.regionId;
            this.scheduleStatus = builder.scheduleStatus;
            this.scheduleType = builder.scheduleType;
            this.sink = builder.sink;
            this.source = builder.source;
            this.updateTime = builder.updateTime;
            this.version = builder.version;
            this.workspace = builder.workspace;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Pipelines create() {
            return builder().build();
        }

        /**
         * @return committedWatermark
         */
        public Long getCommittedWatermark() {
            return this.committedWatermark;
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return executePolicy
         */
        public ExecutePolicy getExecutePolicy() {
            return this.executePolicy;
        }

        /**
         * @return lastRunId
         */
        public String getLastRunId() {
            return this.lastRunId;
        }

        /**
         * @return lastRunStatus
         */
        public String getLastRunStatus() {
            return this.lastRunStatus;
        }

        /**
         * @return nextTriggerTime
         */
        public Long getNextTriggerTime() {
            return this.nextTriggerTime;
        }

        /**
         * @return pausedReason
         */
        public String getPausedReason() {
            return this.pausedReason;
        }

        /**
         * @return pipeline
         */
        public Pipeline getPipeline() {
            return this.pipeline;
        }

        /**
         * @return pipelineKind
         */
        public String getPipelineKind() {
            return this.pipelineKind;
        }

        /**
         * @return pipelineName
         */
        public String getPipelineName() {
            return this.pipelineName;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return scheduleStatus
         */
        public String getScheduleStatus() {
            return this.scheduleStatus;
        }

        /**
         * @return scheduleType
         */
        public String getScheduleType() {
            return this.scheduleType;
        }

        /**
         * @return sink
         */
        public PipelinesSink getSink() {
            return this.sink;
        }

        /**
         * @return source
         */
        public Source getSource() {
            return this.source;
        }

        /**
         * @return updateTime
         */
        public String getUpdateTime() {
            return this.updateTime;
        }

        /**
         * @return version
         */
        public Integer getVersion() {
            return this.version;
        }

        /**
         * @return workspace
         */
        public String getWorkspace() {
            return this.workspace;
        }

        public static final class Builder {
            private Long committedWatermark; 
            private String createTime; 
            private String description; 
            private ExecutePolicy executePolicy; 
            private String lastRunId; 
            private String lastRunStatus; 
            private Long nextTriggerTime; 
            private String pausedReason; 
            private Pipeline pipeline; 
            private String pipelineKind; 
            private String pipelineName; 
            private String regionId; 
            private String scheduleStatus; 
            private String scheduleType; 
            private PipelinesSink sink; 
            private Source source; 
            private String updateTime; 
            private Integer version; 
            private String workspace; 

            private Builder() {
            } 

            private Builder(Pipelines model) {
                this.committedWatermark = model.committedWatermark;
                this.createTime = model.createTime;
                this.description = model.description;
                this.executePolicy = model.executePolicy;
                this.lastRunId = model.lastRunId;
                this.lastRunStatus = model.lastRunStatus;
                this.nextTriggerTime = model.nextTriggerTime;
                this.pausedReason = model.pausedReason;
                this.pipeline = model.pipeline;
                this.pipelineKind = model.pipelineKind;
                this.pipelineName = model.pipelineName;
                this.regionId = model.regionId;
                this.scheduleStatus = model.scheduleStatus;
                this.scheduleType = model.scheduleType;
                this.sink = model.sink;
                this.source = model.source;
                this.updateTime = model.updateTime;
                this.version = model.version;
                this.workspace = model.workspace;
            } 

            /**
             * <p>The timestamp of the committed watermark.</p>
             * 
             * <strong>example:</strong>
             * <p>1767225600</p>
             */
            public Builder committedWatermark(Long committedWatermark) {
                this.committedWatermark = committedWatermark;
                return this;
            }

            /**
             * <p>The time when the pipeline was created. The time is in the ISO 8601 standard in UTC.</p>
             * <p>Use the UTC time format: yyyy-MM-ddTHH:mm:ssZ</p>
             * 
             * <strong>example:</strong>
             * <p>2026-01-01T00:00:00Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The description of the pipeline.</p>
             * 
             * <strong>example:</strong>
             * <p>My pipeline</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The execution policy.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;mode&quot;:&quot;RunOnce&quot;,&quot;runOnce&quot;:{&quot;fromTime&quot;:1735660800000,&quot;toTime&quot;:1735747200000}}</p>
             */
            public Builder executePolicy(ExecutePolicy executePolicy) {
                this.executePolicy = executePolicy;
                return this;
            }

            /**
             * <p>The ID of the last run.</p>
             * 
             * <strong>example:</strong>
             * <p>run-20260101-0001</p>
             */
            public Builder lastRunId(String lastRunId) {
                this.lastRunId = lastRunId;
                return this;
            }

            /**
             * <p>The status of the last run.</p>
             * 
             * <strong>example:</strong>
             * <p>Running</p>
             */
            public Builder lastRunStatus(String lastRunStatus) {
                this.lastRunStatus = lastRunStatus;
                return this;
            }

            /**
             * <p>The timestamp of the next scheduled trigger.</p>
             * 
             * <strong>example:</strong>
             * <p>1767229200</p>
             */
            public Builder nextTriggerTime(Long nextTriggerTime) {
                this.nextTriggerTime = nextTriggerTime;
                return this;
            }

            /**
             * <p>The reason for the schedule pause.</p>
             * 
             * <strong>example:</strong>
             * <p>manual</p>
             */
            public Builder pausedReason(String pausedReason) {
                this.pausedReason = pausedReason;
                return this;
            }

            /**
             * <p>The orchestration configuration of the pipeline.</p>
             */
            public Builder pipeline(Pipeline pipeline) {
                this.pipeline = pipeline;
                return this;
            }

            /**
             * <p>The type of the pipeline.</p>
             * 
             * <strong>example:</strong>
             * <p>ORCHESTRATION</p>
             */
            public Builder pipelineKind(String pipelineKind) {
                this.pipelineKind = pipelineKind;
                return this;
            }

            /**
             * <p>The name of the pipeline.</p>
             * 
             * <strong>example:</strong>
             * <p>my-pipeline</p>
             */
            public Builder pipelineName(String pipelineName) {
                this.pipelineName = pipelineName;
                return this;
            }

            /**
             * <p>The region ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The schedule status. Valid values: None for no scheduling in RunOnce pipelines, Active, Paused, and Terminated.</p>
             * 
             * <strong>example:</strong>
             * <p>None</p>
             */
            public Builder scheduleStatus(String scheduleStatus) {
                this.scheduleStatus = scheduleStatus;
                return this;
            }

            /**
             * <p>The schedule type. Valid values: RunOnce for one-time execution, and Scheduled for periodic scheduling.</p>
             * 
             * <strong>example:</strong>
             * <p>RunOnce</p>
             */
            public Builder scheduleType(String scheduleType) {
                this.scheduleType = scheduleType;
                return this;
            }

            /**
             * <p>The pipeline sink, which is the destination for data writing.</p>
             */
            public Builder sink(PipelinesSink sink) {
                this.sink = sink;
                return this;
            }

            /**
             * <p>The data source of the pipeline.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;type&quot;:&quot;logstore&quot;,&quot;logstore&quot;:{&quot;project&quot;:&quot;my-sls-project&quot;,&quot;logstore&quot;:&quot;agent-logs&quot;},&quot;inputFields&quot;:[{&quot;name&quot;:&quot;question&quot;,&quot;type&quot;:&quot;text&quot;}]}</p>
             */
            public Builder source(Source source) {
                this.source = source;
                return this;
            }

            /**
             * <p>The time when the pipeline was last updated. The time is in the ISO 8601 standard in UTC.</p>
             * <p>Use the UTC time format: yyyy-MM-ddTHH:mm:ssZ</p>
             * 
             * <strong>example:</strong>
             * <p>2026-01-02T00:00:00Z</p>
             */
            public Builder updateTime(String updateTime) {
                this.updateTime = updateTime;
                return this;
            }

            /**
             * <p>The version number of the pipeline configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder version(Integer version) {
                this.version = version;
                return this;
            }

            /**
             * <p>The workspace associated with the pipeline.</p>
             * 
             * <strong>example:</strong>
             * <p>my-workspace</p>
             */
            public Builder workspace(String workspace) {
                this.workspace = workspace;
                return this;
            }

            public Pipelines build() {
                return new Pipelines(this);
            } 

        } 

    }
}
