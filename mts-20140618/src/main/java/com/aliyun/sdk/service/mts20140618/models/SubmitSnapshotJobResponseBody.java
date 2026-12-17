// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.mts20140618.models;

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
 * {@link SubmitSnapshotJobResponseBody} extends {@link TeaModel}
 *
 * <p>SubmitSnapshotJobResponseBody</p>
 */
public class SubmitSnapshotJobResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SnapshotJob")
    private SnapshotJob snapshotJob;

    private SubmitSnapshotJobResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.snapshotJob = builder.snapshotJob;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitSnapshotJobResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return snapshotJob
     */
    public SnapshotJob getSnapshotJob() {
        return this.snapshotJob;
    }

    public static final class Builder {
        private String requestId; 
        private SnapshotJob snapshotJob; 

        private Builder() {
        } 

        private Builder(SubmitSnapshotJobResponseBody model) {
            this.requestId = model.requestId;
            this.snapshotJob = model.snapshotJob;
        } 

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>19B6D8C5-A5DD-467A-B435-29D393C71E2D</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The snapshot job.</p>
         */
        public Builder snapshotJob(SnapshotJob snapshotJob) {
            this.snapshotJob = snapshotJob;
            return this;
        }

        public SubmitSnapshotJobResponseBody build() {
            return new SubmitSnapshotJobResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link SubmitSnapshotJobResponseBody} extends {@link TeaModel}
     *
     * <p>SubmitSnapshotJobResponseBody</p>
     */
    public static class Input extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Bucket")
        private String bucket;

        @com.aliyun.core.annotation.NameInMap("Location")
        private String location;

        @com.aliyun.core.annotation.NameInMap("Object")
        private String object;

        @com.aliyun.core.annotation.NameInMap("RoleArn")
        private String roleArn;

        private Input(Builder builder) {
            this.bucket = builder.bucket;
            this.location = builder.location;
            this.object = builder.object;
            this.roleArn = builder.roleArn;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Input create() {
            return builder().build();
        }

        /**
         * @return bucket
         */
        public String getBucket() {
            return this.bucket;
        }

        /**
         * @return location
         */
        public String getLocation() {
            return this.location;
        }

        /**
         * @return object
         */
        public String getObject() {
            return this.object;
        }

        /**
         * @return roleArn
         */
        public String getRoleArn() {
            return this.roleArn;
        }

        public static final class Builder {
            private String bucket; 
            private String location; 
            private String object; 
            private String roleArn; 

            private Builder() {
            } 

            private Builder(Input model) {
                this.bucket = model.bucket;
                this.location = model.location;
                this.object = model.object;
                this.roleArn = model.roleArn;
            } 

            /**
             * <p>The OSS bucket where the input file is stored.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder bucket(String bucket) {
                this.bucket = bucket;
                return this;
            }

            /**
             * <p>The data center where the input OSS bucket resides (OSS location).</p>
             * 
             * <strong>example:</strong>
             * <p>example-location&quot;</p>
             */
            public Builder location(String location) {
                this.location = location;
                return this;
            }

            /**
             * <p>The input file (OSS object).</p>
             * 
             * <strong>example:</strong>
             * <p>example.flv</p>
             */
            public Builder object(String object) {
                this.object = object;
                return this;
            }

            /**
             * <p>The ARN of the specified role. Format: acs:ram::$accountID:role/$roleName.</p>
             * 
             * <strong>example:</strong>
             * <p>acs:ram::1:role/testrole</p>
             */
            public Builder roleArn(String roleArn) {
                this.roleArn = roleArn;
                return this;
            }

            public Input build() {
                return new Input(this);
            } 

        } 

    }
    /**
     * 
     * {@link SubmitSnapshotJobResponseBody} extends {@link TeaModel}
     *
     * <p>SubmitSnapshotJobResponseBody</p>
     */
    public static class MNSMessageResult extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ErrorCode")
        private String errorCode;

        @com.aliyun.core.annotation.NameInMap("ErrorMessage")
        private String errorMessage;

        @com.aliyun.core.annotation.NameInMap("MessageId")
        private String messageId;

        private MNSMessageResult(Builder builder) {
            this.errorCode = builder.errorCode;
            this.errorMessage = builder.errorMessage;
            this.messageId = builder.messageId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MNSMessageResult create() {
            return builder().build();
        }

        /**
         * @return errorCode
         */
        public String getErrorCode() {
            return this.errorCode;
        }

        /**
         * @return errorMessage
         */
        public String getErrorMessage() {
            return this.errorMessage;
        }

        /**
         * @return messageId
         */
        public String getMessageId() {
            return this.messageId;
        }

        public static final class Builder {
            private String errorCode; 
            private String errorMessage; 
            private String messageId; 

            private Builder() {
            } 

            private Builder(MNSMessageResult model) {
                this.errorCode = model.errorCode;
                this.errorMessage = model.errorMessage;
                this.messageId = model.messageId;
            } 

            /**
             * <p>The error code returned when the notification fails. This parameter is not returned if the notification is successful.</p>
             * 
             * <strong>example:</strong>
             * <p>InvalidParameter</p>
             */
            public Builder errorCode(String errorCode) {
                this.errorCode = errorCode;
                return this;
            }

            /**
             * <p>The error message returned when the notification fails. This parameter is not returned if the notification is successful.</p>
             * 
             * <strong>example:</strong>
             * <p>The resource operated InputFile is bad</p>
             */
            public Builder errorMessage(String errorMessage) {
                this.errorMessage = errorMessage;
                return this;
            }

            /**
             * <p>The message ID returned when the notification is successful. This parameter is not returned if the notification fails.</p>
             * 
             * <strong>example:</strong>
             * <p>799454621135656C7F815F198A76****</p>
             */
            public Builder messageId(String messageId) {
                this.messageId = messageId;
                return this;
            }

            public MNSMessageResult build() {
                return new MNSMessageResult(this);
            } 

        } 

    }
    /**
     * 
     * {@link SubmitSnapshotJobResponseBody} extends {@link TeaModel}
     *
     * <p>SubmitSnapshotJobResponseBody</p>
     */
    public static class OutputFile extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Bucket")
        private String bucket;

        @com.aliyun.core.annotation.NameInMap("Location")
        private String location;

        @com.aliyun.core.annotation.NameInMap("Object")
        private String object;

        @com.aliyun.core.annotation.NameInMap("RoleArn")
        private String roleArn;

        private OutputFile(Builder builder) {
            this.bucket = builder.bucket;
            this.location = builder.location;
            this.object = builder.object;
            this.roleArn = builder.roleArn;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OutputFile create() {
            return builder().build();
        }

        /**
         * @return bucket
         */
        public String getBucket() {
            return this.bucket;
        }

        /**
         * @return location
         */
        public String getLocation() {
            return this.location;
        }

        /**
         * @return object
         */
        public String getObject() {
            return this.object;
        }

        /**
         * @return roleArn
         */
        public String getRoleArn() {
            return this.roleArn;
        }

        public static final class Builder {
            private String bucket; 
            private String location; 
            private String object; 
            private String roleArn; 

            private Builder() {
            } 

            private Builder(OutputFile model) {
                this.bucket = model.bucket;
                this.location = model.location;
                this.object = model.object;
                this.roleArn = model.roleArn;
            } 

            /**
             * <p>The OSS bucket where the output file is stored.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder bucket(String bucket) {
                this.bucket = bucket;
                return this;
            }

            /**
             * <p>The data center where the output OSS bucket resides (OSS location).</p>
             * 
             * <strong>example:</strong>
             * <p>example-location</p>
             */
            public Builder location(String location) {
                this.location = location;
                return this;
            }

            /**
             * <p>The output file (OSS object).</p>
             * 
             * <strong>example:</strong>
             * <p>test.png</p>
             */
            public Builder object(String object) {
                this.object = object;
                return this;
            }

            /**
             * <p>The ARN of the specified role. Format: acs:ram::$accountID:role/$roleName.</p>
             * 
             * <strong>example:</strong>
             * <p>acs:ram::1:role/testrole</p>
             */
            public Builder roleArn(String roleArn) {
                this.roleArn = roleArn;
                return this;
            }

            public OutputFile build() {
                return new OutputFile(this);
            } 

        } 

    }
    /**
     * 
     * {@link SubmitSnapshotJobResponseBody} extends {@link TeaModel}
     *
     * <p>SubmitSnapshotJobResponseBody</p>
     */
    public static class TileOut extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CellHeight")
        private String cellHeight;

        @com.aliyun.core.annotation.NameInMap("CellSelStep")
        private String cellSelStep;

        @com.aliyun.core.annotation.NameInMap("CellWidth")
        private String cellWidth;

        @com.aliyun.core.annotation.NameInMap("Color")
        private String color;

        @com.aliyun.core.annotation.NameInMap("Columns")
        private String columns;

        @com.aliyun.core.annotation.NameInMap("IsKeepCellPic")
        private String isKeepCellPic;

        @com.aliyun.core.annotation.NameInMap("Lines")
        private String lines;

        @com.aliyun.core.annotation.NameInMap("Margin")
        private String margin;

        @com.aliyun.core.annotation.NameInMap("Padding")
        private String padding;

        private TileOut(Builder builder) {
            this.cellHeight = builder.cellHeight;
            this.cellSelStep = builder.cellSelStep;
            this.cellWidth = builder.cellWidth;
            this.color = builder.color;
            this.columns = builder.columns;
            this.isKeepCellPic = builder.isKeepCellPic;
            this.lines = builder.lines;
            this.margin = builder.margin;
            this.padding = builder.padding;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TileOut create() {
            return builder().build();
        }

        /**
         * @return cellHeight
         */
        public String getCellHeight() {
            return this.cellHeight;
        }

        /**
         * @return cellSelStep
         */
        public String getCellSelStep() {
            return this.cellSelStep;
        }

        /**
         * @return cellWidth
         */
        public String getCellWidth() {
            return this.cellWidth;
        }

        /**
         * @return color
         */
        public String getColor() {
            return this.color;
        }

        /**
         * @return columns
         */
        public String getColumns() {
            return this.columns;
        }

        /**
         * @return isKeepCellPic
         */
        public String getIsKeepCellPic() {
            return this.isKeepCellPic;
        }

        /**
         * @return lines
         */
        public String getLines() {
            return this.lines;
        }

        /**
         * @return margin
         */
        public String getMargin() {
            return this.margin;
        }

        /**
         * @return padding
         */
        public String getPadding() {
            return this.padding;
        }

        public static final class Builder {
            private String cellHeight; 
            private String cellSelStep; 
            private String cellWidth; 
            private String color; 
            private String columns; 
            private String isKeepCellPic; 
            private String lines; 
            private String margin; 
            private String padding; 

            private Builder() {
            } 

            private Builder(TileOut model) {
                this.cellHeight = model.cellHeight;
                this.cellSelStep = model.cellSelStep;
                this.cellWidth = model.cellWidth;
                this.color = model.color;
                this.columns = model.columns;
                this.isKeepCellPic = model.isKeepCellPic;
                this.lines = model.lines;
                this.margin = model.margin;
                this.padding = model.padding;
            } 

            /**
             * <p>The height of a single image. Default value: the height of the snapshot output resolution.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder cellHeight(String cellHeight) {
                this.cellHeight = cellHeight;
                return this;
            }

            /**
             * <p>The step size for selecting a single image.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder cellSelStep(String cellSelStep) {
                this.cellSelStep = cellSelStep;
                return this;
            }

            /**
             * <p>The width of a single image. Default value: the width of the snapshot output resolution.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder cellWidth(String cellWidth) {
                this.cellWidth = cellWidth;
                return this;
            }

            /**
             * <p>The background color.</p>
             * <ul>
             * <li>Default value: <strong>black</strong>.</li>
             * <li>Valid values: <strong>color keyword</strong> and <strong>random</strong>.</li>
             * </ul>
             * <blockquote>
             * <p>A color keyword supports three formats. For example, black can be specified as Black, black, or #000000.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>black</p>
             */
            public Builder color(String color) {
                this.color = color;
                return this;
            }

            /**
             * <p>The number of columns in the image sprite. Default value: <strong>10</strong>.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder columns(String columns) {
                this.columns = columns;
                return this;
            }

            /**
             * <p>Specifies whether to retain the single images. Valid values:</p>
             * <ul>
             * <li><p><strong>true</strong>: Retains the single images.</p>
             * </li>
             * <li><p><strong>false</strong>: Does not retain the single images.</p>
             * </li>
             * <li><p>Default value: <strong>true</strong>.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder isKeepCellPic(String isKeepCellPic) {
                this.isKeepCellPic = isKeepCellPic;
                return this;
            }

            /**
             * <p>The number of rows in the image sprite. Default value: <strong>10</strong>.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder lines(String lines) {
                this.lines = lines;
                return this;
            }

            /**
             * <p>The width of the outer frame.</p>
             * <ul>
             * <li><p>Default value: <strong>0</strong>.</p>
             * </li>
             * <li><p>Unit: pixels.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder margin(String margin) {
                this.margin = margin;
                return this;
            }

            /**
             * <p>The spacing between images.</p>
             * <ul>
             * <li><p>Default value: <strong>0</strong>.</p>
             * </li>
             * <li><p>Unit: pixels.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder padding(String padding) {
                this.padding = padding;
                return this;
            }

            public TileOut build() {
                return new TileOut(this);
            } 

        } 

    }
    /**
     * 
     * {@link SubmitSnapshotJobResponseBody} extends {@link TeaModel}
     *
     * <p>SubmitSnapshotJobResponseBody</p>
     */
    public static class TileOutputFile extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Bucket")
        private String bucket;

        @com.aliyun.core.annotation.NameInMap("Location")
        private String location;

        @com.aliyun.core.annotation.NameInMap("Object")
        private String object;

        @com.aliyun.core.annotation.NameInMap("RoleArn")
        private String roleArn;

        private TileOutputFile(Builder builder) {
            this.bucket = builder.bucket;
            this.location = builder.location;
            this.object = builder.object;
            this.roleArn = builder.roleArn;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TileOutputFile create() {
            return builder().build();
        }

        /**
         * @return bucket
         */
        public String getBucket() {
            return this.bucket;
        }

        /**
         * @return location
         */
        public String getLocation() {
            return this.location;
        }

        /**
         * @return object
         */
        public String getObject() {
            return this.object;
        }

        /**
         * @return roleArn
         */
        public String getRoleArn() {
            return this.roleArn;
        }

        public static final class Builder {
            private String bucket; 
            private String location; 
            private String object; 
            private String roleArn; 

            private Builder() {
            } 

            private Builder(TileOutputFile model) {
                this.bucket = model.bucket;
                this.location = model.location;
                this.object = model.object;
                this.roleArn = model.roleArn;
            } 

            /**
             * <p>The OSS bucket where the output file is stored.</p>
             * 
             * <strong>example:</strong>
             * <p>example</p>
             */
            public Builder bucket(String bucket) {
                this.bucket = bucket;
                return this;
            }

            /**
             * <p>The data center where the output OSS bucket resides (OSS location).</p>
             * 
             * <strong>example:</strong>
             * <p>example-location</p>
             */
            public Builder location(String location) {
                this.location = location;
                return this;
            }

            /**
             * <p>The output file (OSS object).</p>
             * 
             * <strong>example:</strong>
             * <p>example.png</p>
             */
            public Builder object(String object) {
                this.object = object;
                return this;
            }

            /**
             * <p>The ARN of the specified role. Format: acs:ram::$accountID:role/$roleName.</p>
             * 
             * <strong>example:</strong>
             * <p>acs:ram::1:role/testrole</p>
             */
            public Builder roleArn(String roleArn) {
                this.roleArn = roleArn;
                return this;
            }

            public TileOutputFile build() {
                return new TileOutputFile(this);
            } 

        } 

    }
    /**
     * 
     * {@link SubmitSnapshotJobResponseBody} extends {@link TeaModel}
     *
     * <p>SubmitSnapshotJobResponseBody</p>
     */
    public static class TimeArray extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("TimePointList")
        private java.util.List<Long> timePointList;

        private TimeArray(Builder builder) {
            this.timePointList = builder.timePointList;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TimeArray create() {
            return builder().build();
        }

        /**
         * @return timePointList
         */
        public java.util.List<Long> getTimePointList() {
            return this.timePointList;
        }

        public static final class Builder {
            private java.util.List<Long> timePointList; 

            private Builder() {
            } 

            private Builder(TimeArray model) {
                this.timePointList = model.timePointList;
            } 

            /**
             * TimePointList.
             */
            public Builder timePointList(java.util.List<Long> timePointList) {
                this.timePointList = timePointList;
                return this;
            }

            public TimeArray build() {
                return new TimeArray(this);
            } 

        } 

    }
    /**
     * 
     * {@link SubmitSnapshotJobResponseBody} extends {@link TeaModel}
     *
     * <p>SubmitSnapshotJobResponseBody</p>
     */
    public static class SnapshotConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FrameType")
        private String frameType;

        @com.aliyun.core.annotation.NameInMap("Height")
        private String height;

        @com.aliyun.core.annotation.NameInMap("Interval")
        private String interval;

        @com.aliyun.core.annotation.NameInMap("Num")
        private String num;

        @com.aliyun.core.annotation.NameInMap("OutputFile")
        private OutputFile outputFile;

        @com.aliyun.core.annotation.NameInMap("TileOut")
        private TileOut tileOut;

        @com.aliyun.core.annotation.NameInMap("TileOutputFile")
        private TileOutputFile tileOutputFile;

        @com.aliyun.core.annotation.NameInMap("Time")
        private String time;

        @com.aliyun.core.annotation.NameInMap("TimeArray")
        private TimeArray timeArray;

        @com.aliyun.core.annotation.NameInMap("Width")
        private String width;

        private SnapshotConfig(Builder builder) {
            this.frameType = builder.frameType;
            this.height = builder.height;
            this.interval = builder.interval;
            this.num = builder.num;
            this.outputFile = builder.outputFile;
            this.tileOut = builder.tileOut;
            this.tileOutputFile = builder.tileOutputFile;
            this.time = builder.time;
            this.timeArray = builder.timeArray;
            this.width = builder.width;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SnapshotConfig create() {
            return builder().build();
        }

        /**
         * @return frameType
         */
        public String getFrameType() {
            return this.frameType;
        }

        /**
         * @return height
         */
        public String getHeight() {
            return this.height;
        }

        /**
         * @return interval
         */
        public String getInterval() {
            return this.interval;
        }

        /**
         * @return num
         */
        public String getNum() {
            return this.num;
        }

        /**
         * @return outputFile
         */
        public OutputFile getOutputFile() {
            return this.outputFile;
        }

        /**
         * @return tileOut
         */
        public TileOut getTileOut() {
            return this.tileOut;
        }

        /**
         * @return tileOutputFile
         */
        public TileOutputFile getTileOutputFile() {
            return this.tileOutputFile;
        }

        /**
         * @return time
         */
        public String getTime() {
            return this.time;
        }

        /**
         * @return timeArray
         */
        public TimeArray getTimeArray() {
            return this.timeArray;
        }

        /**
         * @return width
         */
        public String getWidth() {
            return this.width;
        }

        public static final class Builder {
            private String frameType; 
            private String height; 
            private String interval; 
            private String num; 
            private OutputFile outputFile; 
            private TileOut tileOut; 
            private TileOutputFile tileOutputFile; 
            private String time; 
            private TimeArray timeArray; 
            private String width; 

            private Builder() {
            } 

            private Builder(SnapshotConfig model) {
                this.frameType = model.frameType;
                this.height = model.height;
                this.interval = model.interval;
                this.num = model.num;
                this.outputFile = model.outputFile;
                this.tileOut = model.tileOut;
                this.tileOutputFile = model.tileOutputFile;
                this.time = model.time;
                this.timeArray = model.timeArray;
                this.width = model.width;
            } 

            /**
             * <p>The snapshot type. Default value: <strong>normal</strong>. Valid values:</p>
             * <ul>
             * <li><strong>normal</strong>: normal frame.</li>
             * <li><strong>intra</strong>: I-frame (keyframe).</li>
             * </ul>
             * <blockquote>
             * <p>If the FrameType parameter Settings in the request parameter is I-frame (keyframe), only keyframes are captured. If the specified time point is not a keyframe, the nearest keyframe is captured. Under the same snapshot rules, capturing keyframes is faster than capturing normal frames.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>intra</p>
             */
            public Builder frameType(String frameType) {
                this.frameType = frameType;
                return this;
            }

            /**
             * <p>The height of the output snapshot image.</p>
             * 
             * <strong>example:</strong>
             * <p>8</p>
             */
            public Builder height(String height) {
                this.height = height;
                return this;
            }

            /**
             * <p>The time interval between snapshots.</p>
             * <ul>
             * <li>If this parameter is specified, sequential snapshots are taken, and the value must be greater than 0.</li>
             * <li>Unit: seconds.</li>
             * <li>Default value: <strong>10</strong>.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder interval(String interval) {
                this.interval = interval;
                return this;
            }

            /**
             * <p>The number of snapshots. If this parameter is specified, sequential snapshots are taken.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder num(String num) {
                this.num = num;
                return this;
            }

            /**
             * <p>The OSS configuration for the snapshot output.</p>
             */
            public Builder outputFile(OutputFile outputFile) {
                this.outputFile = outputFile;
                return this;
            }

            /**
             * <p>The image sprite configuration.</p>
             */
            public Builder tileOut(TileOut tileOut) {
                this.tileOut = tileOut;
                return this;
            }

            /**
             * <p>The OSS configuration for the output image sprite.</p>
             */
            public Builder tileOutputFile(TileOutputFile tileOutputFile) {
                this.tileOutputFile = tileOutputFile;
                return this;
            }

            /**
             * <p>The start time of the snapshot. Unit: milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder time(String time) {
                this.time = time;
                return this;
            }

            /**
             * TimeArray.
             */
            public Builder timeArray(TimeArray timeArray) {
                this.timeArray = timeArray;
                return this;
            }

            /**
             * <p>The width of the output snapshot image.</p>
             * 
             * <strong>example:</strong>
             * <p>8</p>
             */
            public Builder width(String width) {
                this.width = width;
                return this;
            }

            public SnapshotConfig build() {
                return new SnapshotConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link SubmitSnapshotJobResponseBody} extends {@link TeaModel}
     *
     * <p>SubmitSnapshotJobResponseBody</p>
     */
    public static class SnapshotJob extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Code")
        private String code;

        @com.aliyun.core.annotation.NameInMap("Count")
        private String count;

        @com.aliyun.core.annotation.NameInMap("CreationTime")
        private String creationTime;

        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("Input")
        private Input input;

        @com.aliyun.core.annotation.NameInMap("MNSMessageResult")
        private MNSMessageResult MNSMessageResult;

        @com.aliyun.core.annotation.NameInMap("Message")
        private String message;

        @com.aliyun.core.annotation.NameInMap("PipelineId")
        private String pipelineId;

        @com.aliyun.core.annotation.NameInMap("SnapshotConfig")
        private SnapshotConfig snapshotConfig;

        @com.aliyun.core.annotation.NameInMap("State")
        private String state;

        @com.aliyun.core.annotation.NameInMap("TileCount")
        private String tileCount;

        @com.aliyun.core.annotation.NameInMap("UserData")
        private String userData;

        private SnapshotJob(Builder builder) {
            this.code = builder.code;
            this.count = builder.count;
            this.creationTime = builder.creationTime;
            this.id = builder.id;
            this.input = builder.input;
            this.MNSMessageResult = builder.MNSMessageResult;
            this.message = builder.message;
            this.pipelineId = builder.pipelineId;
            this.snapshotConfig = builder.snapshotConfig;
            this.state = builder.state;
            this.tileCount = builder.tileCount;
            this.userData = builder.userData;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SnapshotJob create() {
            return builder().build();
        }

        /**
         * @return code
         */
        public String getCode() {
            return this.code;
        }

        /**
         * @return count
         */
        public String getCount() {
            return this.count;
        }

        /**
         * @return creationTime
         */
        public String getCreationTime() {
            return this.creationTime;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return input
         */
        public Input getInput() {
            return this.input;
        }

        /**
         * @return MNSMessageResult
         */
        public MNSMessageResult getMNSMessageResult() {
            return this.MNSMessageResult;
        }

        /**
         * @return message
         */
        public String getMessage() {
            return this.message;
        }

        /**
         * @return pipelineId
         */
        public String getPipelineId() {
            return this.pipelineId;
        }

        /**
         * @return snapshotConfig
         */
        public SnapshotConfig getSnapshotConfig() {
            return this.snapshotConfig;
        }

        /**
         * @return state
         */
        public String getState() {
            return this.state;
        }

        /**
         * @return tileCount
         */
        public String getTileCount() {
            return this.tileCount;
        }

        /**
         * @return userData
         */
        public String getUserData() {
            return this.userData;
        }

        public static final class Builder {
            private String code; 
            private String count; 
            private String creationTime; 
            private String id; 
            private Input input; 
            private MNSMessageResult MNSMessageResult; 
            private String message; 
            private String pipelineId; 
            private SnapshotConfig snapshotConfig; 
            private String state; 
            private String tileCount; 
            private String userData; 

            private Builder() {
            } 

            private Builder(SnapshotJob model) {
                this.code = model.code;
                this.count = model.count;
                this.creationTime = model.creationTime;
                this.id = model.id;
                this.input = model.input;
                this.MNSMessageResult = model.MNSMessageResult;
                this.message = model.message;
                this.pipelineId = model.pipelineId;
                this.snapshotConfig = model.snapshotConfig;
                this.state = model.state;
                this.tileCount = model.tileCount;
                this.userData = model.userData;
            } 

            /**
             * <p>The error code returned when the snapshot job fails. This parameter is not returned if the job is successful.</p>
             * 
             * <strong>example:</strong>
             * <p>ResourceContentBad</p>
             */
            public Builder code(String code) {
                this.code = code;
                return this;
            }

            /**
             * <p>The number of captured snapshots.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder count(String count) {
                this.count = count;
                return this;
            }

            /**
             * <p>The time when the job was created. The time is displayed in UTC and follows the ISO 8601 standard in the YYYY-MM-DDTHH:mm:ssZ format.</p>
             * 
             * <strong>example:</strong>
             * <p>2021-05-19T03:11:48Z</p>
             */
            public Builder creationTime(String creationTime) {
                this.creationTime = creationTime;
                return this;
            }

            /**
             * <p>The snapshot job ID.</p>
             * 
             * <strong>example:</strong>
             * <p>f4e3b9ba9f3840c39d6e288056f0****</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The job input.</p>
             */
            public Builder input(Input input) {
                this.input = input;
                return this;
            }

            /**
             * <p>The result of the MNS notification for job completion.</p>
             */
            public Builder MNSMessageResult(MNSMessageResult MNSMessageResult) {
                this.MNSMessageResult = MNSMessageResult;
                return this;
            }

            /**
             * <p>The error message returned when the snapshot job fails. This parameter is not returned if the job is successful.</p>
             * 
             * <strong>example:</strong>
             * <p>The resource operated InputFile is bad</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            /**
             * <p>The MPS queue ID.</p>
             * 
             * <strong>example:</strong>
             * <p>dd3dae411e704030b921e52698e5****</p>
             */
            public Builder pipelineId(String pipelineId) {
                this.pipelineId = pipelineId;
                return this;
            }

            /**
             * <p>The snapshot configuration.</p>
             */
            public Builder snapshotConfig(SnapshotConfig snapshotConfig) {
                this.snapshotConfig = snapshotConfig;
                return this;
            }

            /**
             * <p>The snapshot status. Valid values:</p>
             * <ul>
             * <li><p><strong>Submitted</strong>: The job is submitted.</p>
             * </li>
             * <li><p><strong>Snapshoting</strong>: The snapshot is being taken.</p>
             * </li>
             * <li><p><strong>Success</strong>: The snapshot job is successful.</p>
             * </li>
             * <li><p><strong>Fail</strong>: The snapshot job fails.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Snapshoting</p>
             */
            public Builder state(String state) {
                this.state = state;
                return this;
            }

            /**
             * <p>The number of images in the image sprite.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder tileCount(String tileCount) {
                this.tileCount = tileCount;
                return this;
            }

            /**
             * <p>The custom user data.</p>
             * 
             * <strong>example:</strong>
             * <p>testid-001</p>
             */
            public Builder userData(String userData) {
                this.userData = userData;
                return this;
            }

            public SnapshotJob build() {
                return new SnapshotJob(this);
            } 

        } 

    }
}
