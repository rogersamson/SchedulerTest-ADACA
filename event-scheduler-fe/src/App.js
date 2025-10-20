import logo from './logo.svg';
import './App.css';
import Button from '@mui/material/Button';
import React, { useEffect, useState } from "react";
import axios from "axios";


import { styled } from '@mui/material/styles';
import Table from '@mui/material/Table';
import TableBody from '@mui/material/TableBody';
import TableCell, { tableCellClasses } from '@mui/material/TableCell';
import TableContainer from '@mui/material/TableContainer';
import TableHead from '@mui/material/TableHead';
import TableRow from '@mui/material/TableRow';
import Paper from '@mui/material/Paper';
import { DemoContainer } from '@mui/x-date-pickers/internals/demo';
import { AdapterDayjs } from '@mui/x-date-pickers/AdapterDayjs';
import { LocalizationProvider } from '@mui/x-date-pickers/LocalizationProvider';
import { DateTimePicker } from '@mui/x-date-pickers/DateTimePicker';
import { Box } from '@mui/material';


function App() {
    const StyledTableCell = styled(TableCell)(({ theme }) => ({
        [`&.${tableCellClasses.head}`]: {
            backgroundColor: theme.palette.common.black,
            color: theme.palette.common.white,
        },
        [`&.${tableCellClasses.body}`]: {
            fontSize: 14,
        },
    }));

    const StyledTableRow = styled(TableRow)(({ theme }) => ({
        '&:nth-of-type(odd)': {
            backgroundColor: theme.palette.action.hover,
        },
        // hide last border
        '&:last-child td, &:last-child th': {
            border: 0,
        },
    }));


    const [data, setData] = useState([]);


    useEffect(() => {
        // Make GET request to fetch data
        axios
            .get('http://127.0.0.1:8080/fetch-sessions?sortby=starttime')
            .then((response) => {
                setData(response.data);
                console.log(response.data);
            })
            .catch((err) => {

            });
    }, []);

    const populateTableSortVip = (e) => {
        try {
            axios
                .get('http://127.0.0.1:8080/fetch-sessions?sortby=vip')
                .then((response) => {
                    setData(response.data);
                    console.log(response.data);
                })
                .catch((err) => {
                    console.error(err);
                });
        } catch (error) {
            console.error(error);
        }
    }

    const populateTableSortPriority = (e) => {
        try {
            axios
                .get('http://127.0.0.1:8080/fetch-sessions?sortby=priority')
                .then((response) => {
                    setData(response.data);
                    console.log(response.data);
                })
                .catch((err) => {
                    console.error(err);
                });
        } catch (error) {
            console.error(error);
        }
    }

    const populateTableSortStartTime = (e) => {
        try {
            axios
                .get('http://127.0.0.1:8080/fetch-sessions?sortby=starttime')
                .then((response) => {
                    setData(response.data);
                    console.log(response.data);
                })
                .catch((err) => {
                    console.error(err);
                });
        } catch (error) {
            console.error(error);
        }
    }

    // useEffect(() => {
    //     populateTable();
    // })

    const [values, setValues] = useState({
        title: '',
        priority: '',
        speaker: '',
        vip: '',
        startdatetime: '',
        enddatetime: ''
    })

    const handleChanges = (e) => {
        setValues({ ...values, [e.target.name]: [e.target.value] })
    }

    const filterData =(e) =>{
        console.log("FILTERING DATE");
    }
    const handleSubmit = (e) => {
        e.preventDefault();
        console.log(values);
        const userData = {
            title: values.title[0],
            priority: values.priority[0],
            speaker: values.speaker[0],
            vip: values.vip[0],
            startTime: values.startdatetime[0],
            endTime: values.enddatetime[0]
        };

        axios.post('http://127.0.0.1:8080/create-session', userData)
            .then(response => {
                console.log('Event Created:', response.data);
            })
            .catch(error => {
                console.error('Error Creating Event:', error);
                alert(error.responseCode);

            });
        populateTableSortVip();
    }

    const resetInput = () => {
        setValues({
            title: '',
            priority: '',
            speaker: '',
            vip: '',
            startdatetime: '',
            enddatetime: ''
        })
    }
    return (
        <div className='container'  >
            <h1>Event Scheduler</h1>
            <form onSubmit={handleSubmit}>
                <label htmlFor='title'>Title</label>
                <input type='text' name='title' placeholder='enter title' onChange={(e) => handleChanges(e)} required value={values.title} />

                <label htmlFor='priority'>Priority</label>
                <input type='text' name='priority' placeholder='enter priority' onChange={(e) => handleChanges(e)} required value={values.priority} />

                <label htmlFor='speaker'>Speaker</label>
                <input type='text' name='speaker' placeholder='enter speaker' onChange={(e) => handleChanges(e)} required value={values.speaker} />

                <label htmlFor='vip'>VIP</label>
                <input type='text' name='vip' placeholder='enter vip' onChange={(e) => handleChanges(e)} required value={values.vip} />

                <label htmlFor='startdatetime'>Start Date/Time</label>
                <input type='text' name='startdatetime' placeholder='enter start date and time' onChange={(e) => handleChanges(e)} required value={values.startdatetime} />
                
                <label htmlFor='enddatetime'>End Date/Time</label>
                <input type='text' name='enddatetime' placeholder='enter end date and time' onChange={(e) => handleChanges(e)} required value={values.enddatetime} />
                

                <button type='button' onClick={resetInput}>Reset</button>
                <button type='submit'>Add Event</button>
            </form>

            <div className='results'>
                <select >
                    <option value='sortby'>Priority</option>
                    <option value='sortby'>VIP</option>
                    <option value='sortby'>Start Date</option>
                </select>
                <LocalizationProvider dateAdapter={AdapterDayjs}>
                    <DemoContainer components={['DateTimePicker']}>
                        <DateTimePicker label="Start Date and Time" />
                    </DemoContainer>
                </LocalizationProvider>
               
                <LocalizationProvider dateAdapter={AdapterDayjs} >
                    <DemoContainer components={['DateTimePicker']}>
                        <DateTimePicker label="End Date and Time" />
                    </DemoContainer>
                </LocalizationProvider>

               <button type='button' onClick={filterData}  >Filter</button>
            </div >

            <TableContainer component={Paper} >
                <Table sx={{ minWidth: 700 }} aria-label="customized table">

                    <TableHead>
                        <TableRow>
                            <StyledTableCell>Title</StyledTableCell>
                            <StyledTableCell align="right">Priority<button type='button' onClick={populateTableSortPriority}>sort</button> </StyledTableCell>
                            <StyledTableCell align="right">Speaker</StyledTableCell>
                            <StyledTableCell align="right">VIP<button type='button' onClick={populateTableSortVip}>sort</button></StyledTableCell>
                            <StyledTableCell align="right">Start Time<button type='button' onClick={populateTableSortStartTime}>sort</button></StyledTableCell>
                            <StyledTableCell align="right">End Time</StyledTableCell>
                        </TableRow>
                    </TableHead>
                    <TableBody>
                        {data.map((row) => (
                            <StyledTableRow key={row.title}>
                                <StyledTableCell component="th" scope="row">
                                    {row.title}
                                </StyledTableCell>
                                <StyledTableCell align="right">{row.priority}</StyledTableCell>
                                <StyledTableCell align="right">{row.speaker}</StyledTableCell>
                                <StyledTableCell align="right">{row.vip}</StyledTableCell>
                                <StyledTableCell align="right">{row.startTime}</StyledTableCell>
                                <StyledTableCell align="right">{row.endTime}</StyledTableCell>
                            </StyledTableRow>
                        ))}
                    </TableBody>
                </Table>
            </TableContainer>
        </div>
    );
}
export default App;
